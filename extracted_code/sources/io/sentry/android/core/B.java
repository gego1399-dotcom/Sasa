package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import com.google.firebase.messaging.C2637g;
import io.sentry.Attachment;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Message;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes4.dex */
public final class B implements K {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48123a;

    public B(SentryAndroidOptions sentryAndroidOptions) {
        this.f48123a = sentryAndroidOptions;
    }

    @Override // io.sentry.android.core.K
    public final Long a() {
        return io.sentry.android.core.cache.b.z(this.f48123a, "last_anr_report", "ANR");
    }

    @Override // io.sentry.android.core.K
    public final String b() {
        return "ANR";
    }

    @Override // io.sentry.android.core.K
    public final boolean c() {
        return this.f48123a.isReportHistoricalAnrs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.android.core.K
    public final C2637g d(ApplicationExitInfo applicationExitInfo, boolean z5) {
        Km.f fVar;
        byte[] bArr;
        SentryAndroidOptions sentryAndroidOptions = this.f48123a;
        long timestamp = applicationExitInfo.getTimestamp();
        boolean z6 = applicationExitInfo.getImportance() != 100;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    fVar = new Km.f(C.NO_DUMP);
                    traceInputStream = traceInputStream;
                    if (traceInputStream != null) {
                        traceInputStream.close();
                        traceInputStream = traceInputStream;
                    }
                } else {
                    byte[] G5 = Rj.J.G(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(G5)));
                        try {
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                io.sentry.android.core.internal.threaddump.a aVar = new io.sentry.android.core.internal.threaddump.a();
                                aVar.f48453a = readLine;
                                arrayList.add(aVar);
                            }
                            A1.f fVar2 = new A1.f(arrayList);
                            io.sentry.android.core.internal.threaddump.b bVar = new io.sentry.android.core.internal.threaddump.b(sentryAndroidOptions, z6);
                            bVar.d(fVar2);
                            ArrayList arrayList2 = bVar.f48470f;
                            ArrayList arrayList3 = new ArrayList(bVar.f48469e.values());
                            io.sentry.protocol.c cVar = (io.sentry.protocol.c) bVar.f48471g.f47495b;
                            if (arrayList2.isEmpty()) {
                                fVar = new Km.f(C.NO_DUMP);
                                bufferedReader.close();
                                traceInputStream = bufferedReader;
                            } else {
                                Km.f fVar3 = new Km.f(C.DUMP, G5, arrayList2, arrayList3, cVar, 13);
                                bufferedReader.close();
                                fVar = fVar3;
                                traceInputStream = bufferedReader;
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        sentryAndroidOptions.getLogger().j(SentryLevel.WARNING, "Failed to parse ANR thread dump", th2);
                        C c2 = C.ERROR;
                        fVar = new Km.f(c2, G5);
                        traceInputStream = c2;
                    }
                }
            } finally {
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().j(SentryLevel.WARNING, "Failed to read ANR thread dump", th3);
            fVar = new Km.f(C.NO_DUMP);
        }
        io.sentry.protocol.c cVar2 = (io.sentry.protocol.c) fVar.f9364f;
        C c4 = (C) fVar.f9360b;
        if (c4 == C.NO_DUMP) {
            sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
            return null;
        }
        A a2 = new A(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp, z5, z6);
        Hint e10 = io.sentry.util.a.e(a2);
        SentryEvent sentryEvent = new SentryEvent();
        if (c4 == C.ERROR) {
            Message message = new Message();
            message.f49255a = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
            sentryEvent.setMessage(message);
        } else if (c4 == C.DUMP) {
            sentryEvent.setThreads((List) fVar.f9362d);
            ArrayList arrayList4 = (ArrayList) fVar.f9363e;
            if (arrayList4 != null) {
                DebugMeta debugMeta = new DebugMeta();
                debugMeta.b(arrayList4);
                sentryEvent.setDebugMeta(debugMeta);
            }
            if (cVar2 != null) {
                sentryEvent.getContexts().l(cVar2, "art");
            }
        }
        sentryEvent.setLevel(SentryLevel.FATAL);
        sentryEvent.setTimestamp(new Date(timestamp));
        if (sentryAndroidOptions.isAttachAnrThreadDump() && (bArr = (byte[]) fVar.f9361c) != null) {
            e10.setThreadDump(new Attachment(bArr, "thread-dump.txt", "text/plain"));
        }
        return new C2637g(sentryEvent, e10, a2, 8);
    }

    @Override // io.sentry.android.core.K
    public final int e() {
        return 6;
    }
}
