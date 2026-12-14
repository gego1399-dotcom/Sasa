package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: io.sentry.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3865j implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49172a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f49173b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f49174c;

    public C3865j(SentryOptions sentryOptions) {
        this.f49172a = 1;
        this.f49173b = Collections.synchronizedMap(new WeakHashMap());
        this.f49174c = sentryOptions;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent b(SentryEvent sentryEvent, Hint hint) {
        SentryException unhandledException;
        String str;
        Long l10;
        switch (this.f49172a) {
            case 0:
                if (G1.class.isInstance(hint.get("sentry:typeCheckHint")) && (unhandledException = sentryEvent.getUnhandledException()) != null && (str = unhandledException.f49271a) != null && (l10 = unhandledException.f49274d) != null) {
                    Map map = this.f49173b;
                    Long l11 = (Long) map.get(str);
                    if (l11 != null && !l11.equals(l10)) {
                        ((SentryAndroidOptions) this.f49174c).getLogger().n(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", sentryEvent.getEventId());
                        hint.set("sentry:eventDropReason", io.sentry.hints.e.MULTITHREADED_DEDUPLICATION);
                        break;
                    } else {
                        map.put(str, l10);
                        break;
                    }
                }
                break;
            default:
                SentryOptions sentryOptions = this.f49174c;
                if (sentryOptions.isEnableDeduplication()) {
                    Throwable throwable = sentryEvent.getThrowable();
                    if (throwable != null) {
                        Map map2 = this.f49173b;
                        if (!map2.containsKey(throwable)) {
                            ArrayList arrayList = new ArrayList();
                            for (Throwable th2 = throwable; th2.getCause() != null; th2 = th2.getCause()) {
                                arrayList.add(th2.getCause());
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (map2.containsKey(it.next())) {
                                }
                            }
                            map2.put(throwable, null);
                            break;
                        }
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", sentryEvent.getEventId());
                        break;
                    }
                } else {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Event deduplication is disabled.", new Object[0]);
                    break;
                }
                break;
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        switch (this.f49172a) {
            case 0:
                return 7000L;
            default:
                return 1000L;
        }
    }

    public C3865j(SentryAndroidOptions sentryAndroidOptions) {
        this.f49172a = 0;
        this.f49173b = Collections.synchronizedMap(new HashMap());
        this.f49174c = sentryAndroidOptions;
    }
}
