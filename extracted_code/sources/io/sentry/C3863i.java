package io.sentry;

import io.sentry.Scope;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.sentry.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3863i implements IScope {

    /* renamed from: a, reason: collision with root package name */
    public final IScope f49139a;

    /* renamed from: b, reason: collision with root package name */
    public final IScope f49140b;

    /* renamed from: c, reason: collision with root package name */
    public final IScope f49141c;

    public C3863i(IScope iScope, IScope iScope2, IScope iScope3) {
        this.f49139a = iScope;
        this.f49140b = iScope2;
        this.f49141c = iScope3;
    }

    public final Object a(Object obj, Object obj2, Object obj3) {
        int i10 = AbstractC3860h.f49118a[this.f49139a.getOptions().getDefaultScopeType().ordinal()];
        return i10 != 2 ? i10 != 3 ? obj3 : obj : obj2;
    }

    @Override // io.sentry.IScope
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        b(null).addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScope
    public final void addFeatureFlag(String str, Boolean bool) {
        b(null).addFeatureFlag(str, bool);
        ISpan span = getSpan();
        if (span != null) {
            span.addFeatureFlag(str, bool);
        }
    }

    @Override // io.sentry.IScope
    public final void assignTraceContext(SentryEvent sentryEvent) {
        this.f49139a.assignTraceContext(sentryEvent);
    }

    public final IScope b(ScopeType scopeType) {
        IScope iScope = this.f49140b;
        IScope iScope2 = this.f49141c;
        IScope iScope3 = this.f49139a;
        if (scopeType != null) {
            int i10 = AbstractC3860h.f49118a[scopeType.ordinal()];
            if (i10 == 1) {
                return iScope2;
            }
            if (i10 == 2) {
                return iScope;
            }
            if (i10 == 3) {
                return iScope3;
            }
            if (i10 == 4) {
                return this;
            }
        }
        int i11 = AbstractC3860h.f49118a[iScope3.getOptions().getDefaultScopeType().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? iScope2 : iScope3 : iScope : iScope2;
    }

    @Override // io.sentry.IScope
    public final void bindClient(ISentryClient iSentryClient) {
        b(null).bindClient(iSentryClient);
    }

    @Override // io.sentry.IScope
    public final void clear() {
        b(null).clear();
    }

    @Override // io.sentry.IScope
    public final void clearBreadcrumbs() {
        b(null).clearBreadcrumbs();
    }

    @Override // io.sentry.IScope
    public final void clearSession() {
        b(null).clearSession();
    }

    @Override // io.sentry.IScope
    public final void clearTransaction() {
        b(null).clearTransaction();
    }

    @Override // io.sentry.IScope
    public final Session endSession() {
        return b(null).endSession();
    }

    @Override // io.sentry.IScope
    public final List getAttachments() {
        List attachments = this.f49139a.getAttachments();
        List attachments2 = this.f49140b.getAttachments();
        List attachments3 = this.f49141c.getAttachments();
        boolean isEmpty = attachments.isEmpty();
        boolean isEmpty2 = attachments2.isEmpty();
        boolean isEmpty3 = attachments3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (List) a(attachments, attachments2, attachments3);
        }
        if (isEmpty2 && isEmpty3) {
            return attachments;
        }
        if (isEmpty && isEmpty3) {
            return attachments2;
        }
        if (isEmpty && isEmpty2) {
            return attachments3;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(attachments);
        copyOnWriteArrayList.addAll(attachments2);
        copyOnWriteArrayList.addAll(attachments3);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.IScope
    public final Queue getBreadcrumbs() {
        Queue breadcrumbs = this.f49139a.getBreadcrumbs();
        Queue breadcrumbs2 = this.f49140b.getBreadcrumbs();
        IScope iScope = this.f49141c;
        Queue breadcrumbs3 = iScope.getBreadcrumbs();
        boolean isEmpty = breadcrumbs.isEmpty();
        boolean isEmpty2 = breadcrumbs2.isEmpty();
        boolean isEmpty3 = breadcrumbs3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Queue) a(breadcrumbs, breadcrumbs2, breadcrumbs3);
        }
        if (isEmpty2 && isEmpty3) {
            return breadcrumbs;
        }
        if (isEmpty && isEmpty3) {
            return breadcrumbs2;
        }
        if (isEmpty && isEmpty2) {
            return breadcrumbs3;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(breadcrumbs);
        arrayList.addAll(breadcrumbs2);
        arrayList.addAll(breadcrumbs3);
        Collections.sort(arrayList);
        Queue<Breadcrumb> createBreadcrumbsList = Scope.createBreadcrumbsList(iScope.getOptions().getMaxBreadcrumbs());
        createBreadcrumbsList.addAll(arrayList);
        return createBreadcrumbsList;
    }

    @Override // io.sentry.IScope
    public final ISentryClient getClient() {
        ISentryClient client = this.f49141c.getClient();
        if (!(client instanceof C3866j0)) {
            return client;
        }
        ISentryClient client2 = this.f49140b.getClient();
        return !(client2 instanceof C3866j0) ? client2 : this.f49139a.getClient();
    }

    @Override // io.sentry.IScope
    public final Contexts getContexts() {
        IScope iScope = this.f49139a;
        return new C3857g(iScope.getContexts(), this.f49140b.getContexts(), this.f49141c.getContexts(), iScope.getOptions().getDefaultScopeType());
    }

    @Override // io.sentry.IScope
    public final List getEventProcessors() {
        return Hf.c.V(getEventProcessorsWithOrder());
    }

    @Override // io.sentry.IScope
    public final List getEventProcessorsWithOrder() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.f49139a.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.f49140b.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.f49141c.getEventProcessorsWithOrder());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.IScope
    public final Map getExtras() {
        Map extras = this.f49139a.getExtras();
        Map extras2 = this.f49140b.getExtras();
        Map extras3 = this.f49141c.getExtras();
        boolean isEmpty = extras.isEmpty();
        boolean isEmpty2 = extras2.isEmpty();
        boolean isEmpty3 = extras3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) a(extras, extras2, extras3);
        }
        if (isEmpty2 && isEmpty3) {
            return extras;
        }
        if (isEmpty && isEmpty3) {
            return extras2;
        }
        if (isEmpty && isEmpty2) {
            return extras3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(extras);
        concurrentHashMap.putAll(extras2);
        concurrentHashMap.putAll(extras3);
        return concurrentHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c9, code lost:
    
        if (r15 > r17.longValue()) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e4, code lost:
    
        if (r15 > r17.longValue()) goto L74;
     */
    @Override // io.sentry.IScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.featureflags.IFeatureFlagBuffer getFeatureFlagBuffer() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C3863i.getFeatureFlagBuffer():io.sentry.featureflags.IFeatureFlagBuffer");
    }

    @Override // io.sentry.IScope
    public final FeatureFlags getFeatureFlags() {
        return getFeatureFlagBuffer().getFeatureFlags();
    }

    @Override // io.sentry.IScope
    public final List getFingerprint() {
        List fingerprint = this.f49141c.getFingerprint();
        if (!fingerprint.isEmpty()) {
            return fingerprint;
        }
        List fingerprint2 = this.f49140b.getFingerprint();
        return !fingerprint2.isEmpty() ? fingerprint2 : this.f49139a.getFingerprint();
    }

    @Override // io.sentry.IScope
    public final SentryId getLastEventId() {
        return this.f49139a.getLastEventId();
    }

    @Override // io.sentry.IScope
    public final SentryLevel getLevel() {
        SentryLevel level = this.f49141c.getLevel();
        if (level != null) {
            return level;
        }
        SentryLevel level2 = this.f49140b.getLevel();
        return level2 != null ? level2 : this.f49139a.getLevel();
    }

    @Override // io.sentry.IScope
    public final SentryOptions getOptions() {
        return this.f49139a.getOptions();
    }

    @Override // io.sentry.IScope
    public final PropagationContext getPropagationContext() {
        return b(null).getPropagationContext();
    }

    @Override // io.sentry.IScope
    public final SentryId getReplayId() {
        SentryId replayId = this.f49141c.getReplayId();
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!sentryId.equals(replayId)) {
            return replayId;
        }
        SentryId replayId2 = this.f49140b.getReplayId();
        return !sentryId.equals(replayId2) ? replayId2 : this.f49139a.getReplayId();
    }

    @Override // io.sentry.IScope
    public final Request getRequest() {
        Request request = this.f49141c.getRequest();
        if (request != null) {
            return request;
        }
        Request request2 = this.f49140b.getRequest();
        return request2 != null ? request2 : this.f49139a.getRequest();
    }

    @Override // io.sentry.IScope
    public final String getScreen() {
        String screen = this.f49141c.getScreen();
        if (screen != null) {
            return screen;
        }
        String screen2 = this.f49140b.getScreen();
        return screen2 != null ? screen2 : this.f49139a.getScreen();
    }

    @Override // io.sentry.IScope
    public final Session getSession() {
        Session session = this.f49141c.getSession();
        if (session != null) {
            return session;
        }
        Session session2 = this.f49140b.getSession();
        return session2 != null ? session2 : this.f49139a.getSession();
    }

    @Override // io.sentry.IScope
    public final ISpan getSpan() {
        ISpan span = this.f49141c.getSpan();
        if (span != null) {
            return span;
        }
        ISpan span2 = this.f49140b.getSpan();
        return span2 != null ? span2 : this.f49139a.getSpan();
    }

    @Override // io.sentry.IScope
    public final Map getTags() {
        Map tags = this.f49139a.getTags();
        Map tags2 = this.f49140b.getTags();
        Map tags3 = this.f49141c.getTags();
        boolean isEmpty = tags.isEmpty();
        boolean isEmpty2 = tags2.isEmpty();
        boolean isEmpty3 = tags3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) a(tags, tags2, tags3);
        }
        if (isEmpty2 && isEmpty3) {
            return tags;
        }
        if (isEmpty && isEmpty3) {
            return tags2;
        }
        if (isEmpty && isEmpty2) {
            return tags3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(tags);
        concurrentHashMap.putAll(tags2);
        concurrentHashMap.putAll(tags3);
        return concurrentHashMap;
    }

    @Override // io.sentry.IScope
    public final ITransaction getTransaction() {
        ITransaction transaction = this.f49141c.getTransaction();
        if (transaction != null) {
            return transaction;
        }
        ITransaction transaction2 = this.f49140b.getTransaction();
        return transaction2 != null ? transaction2 : this.f49139a.getTransaction();
    }

    @Override // io.sentry.IScope
    public final String getTransactionName() {
        String transactionName = this.f49141c.getTransactionName();
        if (transactionName != null) {
            return transactionName;
        }
        String transactionName2 = this.f49140b.getTransactionName();
        return transactionName2 != null ? transactionName2 : this.f49139a.getTransactionName();
    }

    @Override // io.sentry.IScope
    public final User getUser() {
        User user = this.f49141c.getUser();
        if (user != null) {
            return user;
        }
        User user2 = this.f49140b.getUser();
        return user2 != null ? user2 : this.f49139a.getUser();
    }

    @Override // io.sentry.IScope
    public final void removeAttribute(String str) {
        b(null).removeAttribute(str);
    }

    @Override // io.sentry.IScope
    public final void removeContexts(String str) {
        b(null).removeContexts(str);
    }

    @Override // io.sentry.IScope
    public final void removeExtra(String str) {
        b(null).removeExtra(str);
    }

    @Override // io.sentry.IScope
    public final void removeTag(String str) {
        b(null).removeTag(str);
    }

    @Override // io.sentry.IScope
    public final void replaceOptions(SentryOptions sentryOptions) {
        this.f49139a.replaceOptions(sentryOptions);
    }

    @Override // io.sentry.IScope
    public final void setActiveSpan(ISpan iSpan) {
        this.f49141c.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScope
    public final void setAttribute(SentryAttribute sentryAttribute) {
        b(null).setAttribute(sentryAttribute);
    }

    @Override // io.sentry.IScope
    public final void setAttributes(SentryAttributes sentryAttributes) {
        b(null).setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Boolean bool) {
        b(null).setContexts(str, bool);
    }

    @Override // io.sentry.IScope
    public final void setExtra(String str, String str2) {
        b(null).setExtra(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setFingerprint(List list) {
        b(null).setFingerprint(list);
    }

    @Override // io.sentry.IScope
    public final void setLastEventId(SentryId sentryId) {
        this.f49139a.setLastEventId(sentryId);
        this.f49140b.setLastEventId(sentryId);
        this.f49141c.setLastEventId(sentryId);
    }

    @Override // io.sentry.IScope
    public final void setLevel(SentryLevel sentryLevel) {
        b(null).setLevel(sentryLevel);
    }

    @Override // io.sentry.IScope
    public final void setPropagationContext(PropagationContext propagationContext) {
        b(null).setPropagationContext(propagationContext);
    }

    @Override // io.sentry.IScope
    public final void setReplayId(SentryId sentryId) {
        b(null).setReplayId(sentryId);
    }

    @Override // io.sentry.IScope
    public final void setScreen(String str) {
        b(null).setScreen(str);
    }

    @Override // io.sentry.IScope
    public final void setSpanContext(Throwable th2, ISpan iSpan, String str) {
        this.f49139a.setSpanContext(th2, iSpan, str);
    }

    @Override // io.sentry.IScope
    public final void setTag(String str, String str2) {
        b(null).setTag(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setTransaction(ITransaction iTransaction) {
        b(null).setTransaction(iTransaction);
    }

    @Override // io.sentry.IScope
    public final void setUser(User user) {
        b(null).setUser(user);
    }

    @Override // io.sentry.IScope
    public final Scope.SessionPair startSession() {
        return b(null).startSession();
    }

    @Override // io.sentry.IScope
    public final PropagationContext withPropagationContext(Scope.IWithPropagationContext iWithPropagationContext) {
        return b(null).withPropagationContext(iWithPropagationContext);
    }

    @Override // io.sentry.IScope
    public final Session withSession(Scope.IWithSession iWithSession) {
        return b(null).withSession(iWithSession);
    }

    @Override // io.sentry.IScope
    public final void withTransaction(Scope.IWithTransaction iWithTransaction) {
        b(null).withTransaction(iWithTransaction);
    }

    @Override // io.sentry.IScope
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final IScope m63clone() {
        return new C3863i(this.f49139a, this.f49140b.m55clone(), this.f49141c.m55clone());
    }

    @Override // io.sentry.IScope
    public final void setAttribute(String str, Object obj) {
        b(null).setAttribute(str, obj);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Character ch2) {
        b(null).setContexts(str, ch2);
    }

    @Override // io.sentry.IScope
    public final void setTransaction(String str) {
        b(null).setTransaction(str);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Number number) {
        b(null).setContexts(str, number);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object obj) {
        b(null).setContexts(str, obj);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, String str2) {
        b(null).setContexts(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Collection collection) {
        b(null).setContexts(str, collection);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object[] objArr) {
        b(null).setContexts(str, objArr);
    }
}
