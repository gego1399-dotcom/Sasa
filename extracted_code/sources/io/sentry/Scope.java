package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class Scope implements IScope {
    private WeakReference<ISpan> activeSpan;
    private List<Attachment> attachments;
    private Map<String, SentryAttribute> attributes;
    private volatile Queue<Breadcrumb> breadcrumbs;
    private ISentryClient client;
    private Contexts contexts;
    private List<io.sentry.internal.eventprocessor.a> eventProcessors;
    private Map<String, Object> extra;
    private final IFeatureFlagBuffer featureFlags;
    private List<String> fingerprint;
    private volatile SentryId lastEventId;
    private SentryLevel level;
    private volatile SentryOptions options;
    private PropagationContext propagationContext;
    private final AutoClosableReentrantLock propagationContextLock;
    private SentryId replayId;
    private Request request;
    private String screen;
    private volatile Session session;
    private final AutoClosableReentrantLock sessionLock;
    private Map<String, String> tags;
    private final Map<Throwable, io.sentry.util.i> throwableToSpan;
    private ITransaction transaction;
    private final AutoClosableReentrantLock transactionLock;
    private String transactionName;
    private User user;

    public interface IWithPropagationContext {
        void accept(PropagationContext propagationContext);
    }

    /* loaded from: classes4.dex */
    public interface IWithSession {
        void accept(Session session);
    }

    /* loaded from: classes4.dex */
    public interface IWithTransaction {
        void accept(ITransaction iTransaction);
    }

    public static final class SessionPair {
        private final Session current;
        private final Session previous;

        public SessionPair(Session session, Session session2) {
            this.current = session;
            this.previous = session2;
        }

        public Session getCurrent() {
            return this.current;
        }

        public Session getPrevious() {
            return this.previous;
        }
    }

    public Scope(SentryOptions sentryOptions) {
        this.activeSpan = new WeakReference<>(null);
        this.fingerprint = new ArrayList();
        this.tags = new ConcurrentHashMap();
        this.attributes = new ConcurrentHashMap();
        this.extra = new ConcurrentHashMap();
        this.eventProcessors = new CopyOnWriteArrayList();
        this.sessionLock = new AutoClosableReentrantLock();
        this.transactionLock = new AutoClosableReentrantLock();
        this.propagationContextLock = new AutoClosableReentrantLock();
        this.contexts = new Contexts();
        this.attachments = new CopyOnWriteArrayList();
        SentryId sentryId = SentryId.EMPTY_ID;
        this.replayId = sentryId;
        this.client = C3866j0.f49175a;
        this.throwableToSpan = Collections.synchronizedMap(new WeakHashMap());
        io.sentry.util.a.p(sentryOptions, "SentryOptions is required.");
        this.options = sentryOptions;
        this.breadcrumbs = createBreadcrumbsList(this.options.getMaxBreadcrumbs());
        int maxFeatureFlags = sentryOptions.getMaxFeatureFlags();
        this.featureFlags = maxFeatureFlags > 0 ? new io.sentry.featureflags.b(maxFeatureFlags) : io.sentry.featureflags.c.f49103a;
        this.propagationContext = new PropagationContext();
        this.lastEventId = sentryId;
    }

    public static Queue<Breadcrumb> createBreadcrumbsList(int i10) {
        return i10 > 0 ? new C1(new C3851e(i10)) : new r();
    }

    private Breadcrumb executeBeforeBreadcrumb(SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback, Breadcrumb breadcrumb, Hint hint) {
        try {
            io.sentry.util.l a2 = io.sentry.util.m.a();
            try {
                breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
                if (a2 == null) {
                    return breadcrumb;
                }
                a2.close();
                return breadcrumb;
            } finally {
            }
        } catch (Throwable th2) {
            this.options.getLogger().j(SentryLevel.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", th2);
            if (th2.getMessage() != null) {
                breadcrumb.setData("sentry:message", th2.getMessage());
            }
            return breadcrumb;
        }
    }

    public void addAttachment(Attachment attachment) {
        this.attachments.add(attachment);
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().h(attachment);
        }
    }

    @Override // io.sentry.IScope
    public void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        if (breadcrumb == null || (this.breadcrumbs instanceof r) || io.sentry.util.m.b()) {
            return;
        }
        SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumb = this.options.getBeforeBreadcrumb();
        if (beforeBreadcrumb != null) {
            if (hint == null) {
                hint = new Hint();
            }
            breadcrumb = executeBeforeBreadcrumb(beforeBreadcrumb, breadcrumb, hint);
        }
        if (breadcrumb == null) {
            this.options.getLogger().n(SentryLevel.INFO, "Breadcrumb was dropped by beforeBreadcrumb", new Object[0]);
            return;
        }
        this.breadcrumbs.add(breadcrumb);
        for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
            iScopeObserver.addBreadcrumb(breadcrumb);
            iScopeObserver.b(this.breadcrumbs);
        }
    }

    public void addEventProcessor(EventProcessor eventProcessor) {
        this.eventProcessors.add(new io.sentry.internal.eventprocessor.a(eventProcessor, eventProcessor.getOrder()));
    }

    @Override // io.sentry.IScope
    public void addFeatureFlag(String str, Boolean bool) {
        this.featureFlags.y(str, bool);
    }

    @Override // io.sentry.IScope
    public void assignTraceContext(SentryEvent sentryEvent) {
        io.sentry.util.i iVar;
        ISpan iSpan;
        if (!this.options.isTracingEnabled() || sentryEvent.getThrowable() == null || (iVar = this.throwableToSpan.get(K0.c.y(sentryEvent.getThrowable()))) == null) {
            return;
        }
        WeakReference weakReference = (WeakReference) iVar.a();
        if (sentryEvent.getContexts().j() == null && (iSpan = (ISpan) weakReference.get()) != null) {
            sentryEvent.getContexts().x(iSpan.r());
        }
        String str = (String) iVar.b();
        if (sentryEvent.getTransaction() != null || str == null) {
            return;
        }
        sentryEvent.setTransaction(str);
    }

    @Override // io.sentry.IScope
    public void bindClient(ISentryClient iSentryClient) {
        this.client = iSentryClient;
    }

    @Override // io.sentry.IScope
    public void clear() {
        this.level = null;
        this.user = null;
        this.request = null;
        this.screen = null;
        this.fingerprint.clear();
        clearBreadcrumbs();
        this.tags.clear();
        this.attributes.clear();
        this.extra.clear();
        this.contexts.a();
        this.eventProcessors.clear();
        clearTransaction();
        clearAttachments();
        clearFeatureFlags();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().d(this.contexts);
        }
    }

    public void clearAttachments() {
        this.attachments.clear();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // io.sentry.IScope
    public void clearBreadcrumbs() {
        this.breadcrumbs.clear();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().b(this.breadcrumbs);
        }
    }

    public void clearFeatureFlags() {
        this.featureFlags.clear();
    }

    @Override // io.sentry.IScope
    public void clearSession() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            this.session = null;
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public void clearTransaction() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            this.transaction = null;
            autoClosableReentrantLock.close();
            this.transactionName = null;
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.setTransaction(null);
                iScopeObserver.c(null, this);
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public Session endSession() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            Session session = null;
            if (this.session != null) {
                Session session2 = this.session;
                session2.getClass();
                session2.b(new Date());
                this.options.getContinuousProfiler().b();
                Session clone = this.session.clone();
                this.session = null;
                session = clone;
            }
            autoClosableReentrantLock.close();
            return session;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public List<Attachment> getAttachments() {
        return new CopyOnWriteArrayList(this.attachments);
    }

    public Map<String, SentryAttribute> getAttributes() {
        return io.sentry.util.a.m(this.attributes);
    }

    @Override // io.sentry.IScope
    public Queue<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    @Override // io.sentry.IScope
    public ISentryClient getClient() {
        return this.client;
    }

    @Override // io.sentry.IScope
    public Contexts getContexts() {
        return this.contexts;
    }

    @Override // io.sentry.IScope
    public List<EventProcessor> getEventProcessors() {
        return Hf.c.V(this.eventProcessors);
    }

    @Override // io.sentry.IScope
    public List<io.sentry.internal.eventprocessor.a> getEventProcessorsWithOrder() {
        return this.eventProcessors;
    }

    @Override // io.sentry.IScope
    public Map<String, Object> getExtras() {
        return this.extra;
    }

    @Override // io.sentry.IScope
    public IFeatureFlagBuffer getFeatureFlagBuffer() {
        return this.featureFlags;
    }

    @Override // io.sentry.IScope
    public FeatureFlags getFeatureFlags() {
        return this.featureFlags.getFeatureFlags();
    }

    @Override // io.sentry.IScope
    public List<String> getFingerprint() {
        return this.fingerprint;
    }

    @Override // io.sentry.IScope
    public SentryId getLastEventId() {
        return this.lastEventId;
    }

    @Override // io.sentry.IScope
    public SentryLevel getLevel() {
        return this.level;
    }

    @Override // io.sentry.IScope
    public SentryOptions getOptions() {
        return this.options;
    }

    @Override // io.sentry.IScope
    public PropagationContext getPropagationContext() {
        return this.propagationContext;
    }

    @Override // io.sentry.IScope
    public SentryId getReplayId() {
        return this.replayId;
    }

    @Override // io.sentry.IScope
    public Request getRequest() {
        return this.request;
    }

    @Override // io.sentry.IScope
    public String getScreen() {
        return this.screen;
    }

    @Override // io.sentry.IScope
    public Session getSession() {
        return this.session;
    }

    @Override // io.sentry.IScope
    public ISpan getSpan() {
        ISpan o3;
        ISpan iSpan = this.activeSpan.get();
        if (iSpan != null) {
            return iSpan;
        }
        ITransaction iTransaction = this.transaction;
        return (iTransaction == null || (o3 = iTransaction.o()) == null) ? iTransaction : o3;
    }

    @Override // io.sentry.IScope
    public Map<String, String> getTags() {
        return io.sentry.util.a.m(this.tags);
    }

    @Override // io.sentry.IScope
    public ITransaction getTransaction() {
        return this.transaction;
    }

    @Override // io.sentry.IScope
    public String getTransactionName() {
        ITransaction iTransaction = this.transaction;
        return iTransaction != null ? iTransaction.getName() : this.transactionName;
    }

    @Override // io.sentry.IScope
    public User getUser() {
        return this.user;
    }

    @Override // io.sentry.IScope
    public void removeAttribute(String str) {
        if (str == null) {
            return;
        }
        this.attributes.remove(str);
    }

    @Override // io.sentry.IScope
    public void removeContexts(String str) {
        if (str == null) {
            return;
        }
        this.contexts.n(str);
    }

    @Override // io.sentry.IScope
    public void removeExtra(String str) {
        if (str == null) {
            return;
        }
        this.extra.remove(str);
        for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
            iScopeObserver.removeExtra(str);
            iScopeObserver.g(this.extra);
        }
    }

    @Override // io.sentry.IScope
    public void removeTag(String str) {
        if (str == null) {
            return;
        }
        this.tags.remove(str);
        for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
            iScopeObserver.removeTag(str);
            iScopeObserver.a(this.tags);
        }
    }

    @Override // io.sentry.IScope
    public void replaceOptions(SentryOptions sentryOptions) {
        this.options = sentryOptions;
        Queue<Breadcrumb> queue = this.breadcrumbs;
        this.breadcrumbs = createBreadcrumbsList(sentryOptions.getMaxBreadcrumbs());
        Iterator<Breadcrumb> it = queue.iterator();
        while (it.hasNext()) {
            addBreadcrumb(it.next());
        }
    }

    @Override // io.sentry.IScope
    public void setActiveSpan(ISpan iSpan) {
        this.activeSpan = new WeakReference<>(iSpan);
    }

    @Override // io.sentry.IScope
    public void setAttribute(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            removeAttribute(str);
        } else {
            this.attributes.put(str, SentryAttribute.b(obj, str));
        }
    }

    @Override // io.sentry.IScope
    public void setAttributes(SentryAttributes sentryAttributes) {
        if (sentryAttributes != null) {
            throw null;
        }
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object obj) {
        if (str == null) {
            return;
        }
        this.contexts.l(obj, str);
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().d(this.contexts);
        }
    }

    @Override // io.sentry.IScope
    public void setExtra(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            removeExtra(str);
            return;
        }
        this.extra.put(str, str2);
        for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
            iScopeObserver.setExtra(str, str2);
            iScopeObserver.g(this.extra);
        }
    }

    @Override // io.sentry.IScope
    public void setFingerprint(List<String> list) {
        if (list == null) {
            return;
        }
        this.fingerprint = new ArrayList(list);
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setFingerprint(list);
        }
    }

    @Override // io.sentry.IScope
    public void setLastEventId(SentryId sentryId) {
        this.lastEventId = sentryId;
    }

    @Override // io.sentry.IScope
    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setLevel(sentryLevel);
        }
    }

    @Override // io.sentry.IScope
    public void setPropagationContext(PropagationContext propagationContext) {
        this.propagationContext = propagationContext;
        z1 z1Var = new z1(propagationContext.f47909a, propagationContext.f47910b, "default", null);
        z1Var.f49712i = "auto";
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().c(z1Var, this);
        }
    }

    @Override // io.sentry.IScope
    public void setReplayId(SentryId sentryId) {
        this.replayId = sentryId;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setReplayId(sentryId);
        }
    }

    public void setRequest(Request request) {
        this.request = request;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().e(request);
        }
    }

    @Override // io.sentry.IScope
    public void setScreen(String str) {
        this.screen = str;
        Contexts contexts = getContexts();
        C3879a e10 = contexts.e();
        if (e10 == null) {
            e10 = new C3879a();
            contexts.o(e10);
        }
        if (str == null) {
            e10.f49294i = null;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            e10.f49294i = arrayList;
        }
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().d(contexts);
        }
    }

    @Override // io.sentry.IScope
    public void setSpanContext(Throwable th2, ISpan iSpan, String str) {
        io.sentry.util.a.p(th2, "throwable is required");
        io.sentry.util.a.p(iSpan, "span is required");
        io.sentry.util.a.p(str, "transactionName is required");
        Throwable y6 = K0.c.y(th2);
        if (this.throwableToSpan.containsKey(y6)) {
            return;
        }
        this.throwableToSpan.put(y6, new io.sentry.util.i(new WeakReference(iSpan), str));
    }

    @Override // io.sentry.IScope
    public void setTag(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            removeTag(str);
            return;
        }
        this.tags.put(str, str2);
        for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
            iScopeObserver.setTag(str, str2);
            iScopeObserver.a(this.tags);
        }
    }

    @Override // io.sentry.IScope
    public void setTransaction(String str) {
        if (str == null) {
            this.options.getLogger().n(SentryLevel.WARNING, "Transaction cannot be null", new Object[0]);
            return;
        }
        ITransaction iTransaction = this.transaction;
        if (iTransaction != null) {
            iTransaction.e(str, io.sentry.protocol.y.CUSTOM);
        }
        this.transactionName = str;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setTransaction(str);
        }
    }

    @Override // io.sentry.IScope
    public void setUser(User user) {
        this.user = user;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setUser(user);
        }
    }

    @Override // io.sentry.IScope
    public SessionPair startSession() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            if (this.session != null) {
                Session session = this.session;
                session.getClass();
                session.b(new Date());
                this.options.getContinuousProfiler().b();
            }
            Session session2 = this.session;
            SessionPair sessionPair = null;
            if (this.options.getRelease() != null) {
                String distinctId = this.options.getDistinctId();
                User user = this.user;
                this.session = new Session(Session.State.Ok, new Date(), new Date(), 0, distinctId, androidx.room.I.e1(), Boolean.TRUE, null, null, user != null ? user.getIpAddress() : null, null, this.options.getEnvironment(), this.options.getRelease(), null);
                sessionPair = new SessionPair(this.session.clone(), session2 != null ? session2.clone() : null);
            } else {
                this.options.getLogger().n(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
            autoClosableReentrantLock.close();
            return sessionPair;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    @Override // io.sentry.IScope
    public PropagationContext withPropagationContext(IWithPropagationContext iWithPropagationContext) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.propagationContextLock;
        autoClosableReentrantLock.a();
        try {
            iWithPropagationContext.accept(this.propagationContext);
            PropagationContext propagationContext = new PropagationContext(this.propagationContext);
            autoClosableReentrantLock.close();
            return propagationContext;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public Session withSession(IWithSession iWithSession) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            iWithSession.accept(this.session);
            Session clone = this.session != null ? this.session.clone() : null;
            autoClosableReentrantLock.close();
            return clone;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public void withTransaction(IWithTransaction iWithTransaction) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            iWithTransaction.accept(this.transaction);
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IScope m55clone() {
        return new Scope(this);
    }

    @Override // io.sentry.IScope
    public void setAttribute(SentryAttribute sentryAttribute) {
        if (sentryAttribute == null) {
            return;
        }
        this.attributes.put(sentryAttribute.a(), sentryAttribute);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Boolean bool) {
        if (str == null) {
            return;
        }
        if (bool == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, bool);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setTransaction(ITransaction iTransaction) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            this.transaction = iTransaction;
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                if (iTransaction != null) {
                    iScopeObserver.setTransaction(iTransaction.getName());
                    iScopeObserver.c(iTransaction.r(), this);
                } else {
                    iScopeObserver.setTransaction(null);
                    iScopeObserver.c(null, this);
                }
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, str2);
        setContexts(str, hashMap);
    }

    public void addBreadcrumb(Breadcrumb breadcrumb) {
        addBreadcrumb(breadcrumb, null);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Number number) {
        if (str == null) {
            return;
        }
        if (number == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, number);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Collection<?> collection) {
        if (str == null) {
            return;
        }
        if (collection == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, collection);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object[] objArr) {
        if (str == null) {
            return;
        }
        if (objArr == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, objArr);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Character ch2) {
        if (str == null) {
            return;
        }
        if (ch2 == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, ch2);
        setContexts(str, hashMap);
    }

    private Scope(Scope scope) {
        Request request = null;
        this.activeSpan = new WeakReference<>(null);
        this.fingerprint = new ArrayList();
        this.tags = new ConcurrentHashMap();
        this.attributes = new ConcurrentHashMap();
        this.extra = new ConcurrentHashMap();
        this.eventProcessors = new CopyOnWriteArrayList();
        this.sessionLock = new AutoClosableReentrantLock();
        this.transactionLock = new AutoClosableReentrantLock();
        this.propagationContextLock = new AutoClosableReentrantLock();
        this.contexts = new Contexts();
        this.attachments = new CopyOnWriteArrayList();
        this.replayId = SentryId.EMPTY_ID;
        this.client = C3866j0.f49175a;
        this.throwableToSpan = Collections.synchronizedMap(new WeakHashMap());
        this.transaction = scope.transaction;
        this.transactionName = scope.transactionName;
        this.activeSpan = scope.activeSpan;
        this.session = scope.session;
        this.options = scope.options;
        this.level = scope.level;
        this.client = scope.client;
        this.lastEventId = scope.getLastEventId();
        User user = scope.user;
        this.user = user != null ? new User(user) : null;
        this.screen = scope.screen;
        this.replayId = scope.replayId;
        Request request2 = scope.request;
        if (request2 != null) {
            request = new Request();
            request.f49259a = request2.f49259a;
            request.f49263e = request2.f49263e;
            request.f49260b = request2.f49260b;
            request.f49261c = request2.f49261c;
            request.f49264f = io.sentry.util.a.m(request2.f49264f);
            request.f49265g = io.sentry.util.a.m(request2.f49265g);
            request.f49267i = io.sentry.util.a.m(request2.f49267i);
            request.f49270l = io.sentry.util.a.m(request2.f49270l);
            request.f49262d = request2.f49262d;
            request.f49268j = request2.f49268j;
            request.f49266h = request2.f49266h;
            request.f49269k = request2.f49269k;
        }
        this.request = request;
        this.fingerprint = new ArrayList(scope.fingerprint);
        this.eventProcessors = new CopyOnWriteArrayList(scope.eventProcessors);
        Breadcrumb[] breadcrumbArr = (Breadcrumb[]) scope.breadcrumbs.toArray(new Breadcrumb[0]);
        Queue<Breadcrumb> createBreadcrumbsList = createBreadcrumbsList(scope.options.getMaxBreadcrumbs());
        for (Breadcrumb breadcrumb : breadcrumbArr) {
            createBreadcrumbsList.add(new Breadcrumb(breadcrumb));
        }
        this.breadcrumbs = createBreadcrumbsList;
        Map<String, String> map = scope.tags;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.tags = concurrentHashMap;
        Map<String, SentryAttribute> map2 = scope.attributes;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry<String, SentryAttribute> entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.attributes = concurrentHashMap2;
        Map<String, Object> map3 = scope.extra;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        for (Map.Entry<String, Object> entry3 : map3.entrySet()) {
            if (entry3 != null) {
                concurrentHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        this.extra = concurrentHashMap3;
        this.contexts = new Contexts(scope.contexts);
        this.attachments = new CopyOnWriteArrayList(scope.attachments);
        this.featureFlags = scope.featureFlags.clone();
        this.propagationContext = new PropagationContext(scope.propagationContext);
    }
}
