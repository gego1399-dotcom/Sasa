package de;

import A.AbstractC0032a;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.android.recaptcha.internal.I7;
import io.sentry.CheckIn;
import io.sentry.ILogger;
import io.sentry.ISerializer;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.UserFeedback;
import io.sentry.V0;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.j1;
import io.sentry.o1;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final /* synthetic */ class w implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42455a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42456b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42457c;

    public /* synthetic */ w(int i10, Object obj, Object obj2) {
        this.f42455a = i10;
        this.f42456b = obj;
        this.f42457c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedWriter bufferedWriter;
        switch (this.f42455a) {
            case 0:
                F f6 = (F) this.f42456b;
                ie.g gVar = (ie.g) this.f42457c;
                f6.getClass();
                C2957h c2957h = gVar.f47157a;
                ge.d dVar = f6.f42340a;
                le.r rVar = null;
                C2957h c2957h2 = c2957h;
                boolean z5 = false;
                while (true) {
                    if (dVar.isEmpty()) {
                        v vVar = (v) f6.f42340a.s(c2957h);
                        if (vVar == null) {
                            vVar = new v(f6.f42346g);
                            f6.f42340a = f6.f42340a.z(c2957h, vVar);
                        } else if (rVar == null) {
                            rVar = vVar.c(C2957h.f42393d);
                        }
                        N1.b bVar = new N1.b(new le.l(rVar != null ? rVar : le.j.f51404e, gVar.f47158b.f47155g), rVar != null, false);
                        M m = f6.f42341b;
                        m.getClass();
                        return vVar.f(gVar, new I7(c2957h, m), bVar).f47161c.z();
                    }
                    v vVar2 = (v) dVar.f45321a;
                    if (vVar2 != null) {
                        if (rVar == null) {
                            rVar = vVar2.c(c2957h2);
                        }
                        z5 = z5 || vVar2.g();
                    }
                    dVar = dVar.t(c2957h2.isEmpty() ? le.c.b("") : c2957h2.x());
                    c2957h2 = c2957h2.A();
                }
                break;
            case 1:
                ISerializer iSerializer = (ISerializer) this.f42456b;
                SentryBaseEvent sentryBaseEvent = (SentryBaseEvent) this.f42457c;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, V0.f48046d), 512);
                    try {
                        iSerializer.b(sentryBaseEvent, bufferedWriter2);
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        bufferedWriter2.close();
                        byteArrayOutputStream2.close();
                        return byteArray;
                    } finally {
                        try {
                            bufferedWriter2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
            case 2:
                ISerializer iSerializer2 = (ISerializer) this.f42456b;
                UserFeedback userFeedback = (UserFeedback) this.f42457c;
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter3 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream3, V0.f48046d), 512);
                    try {
                        iSerializer2.b(userFeedback, bufferedWriter3);
                        byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                        bufferedWriter3.close();
                        byteArrayOutputStream3.close();
                        return byteArray2;
                    } finally {
                        try {
                            bufferedWriter3.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                    } catch (Throwable th5) {
                        th.addSuppressed(th5);
                    }
                }
            case 3:
                ISerializer iSerializer3 = (ISerializer) this.f42456b;
                CheckIn checkIn = (CheckIn) this.f42457c;
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter4 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream4, V0.f48046d), 512);
                    try {
                        iSerializer3.b(checkIn, bufferedWriter4);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        bufferedWriter4.close();
                        byteArrayOutputStream4.close();
                        return byteArray3;
                    } finally {
                        try {
                            bufferedWriter4.close();
                        } catch (Throwable th6) {
                            th.addSuppressed(th6);
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream4.close();
                    } catch (Throwable th7) {
                        th.addSuppressed(th7);
                    }
                }
            case 4:
                ISerializer iSerializer4 = (ISerializer) this.f42456b;
                j1 j1Var = (j1) this.f42457c;
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter5 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream5, V0.f48046d), 512);
                    try {
                        iSerializer4.b(j1Var, bufferedWriter5);
                        byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                        bufferedWriter5.close();
                        byteArrayOutputStream5.close();
                        return byteArray4;
                    } finally {
                        try {
                            bufferedWriter5.close();
                        } catch (Throwable th8) {
                            th.addSuppressed(th8);
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream5.close();
                    } catch (Throwable th9) {
                        th.addSuppressed(th9);
                    }
                }
            case 5:
                ISerializer iSerializer5 = (ISerializer) this.f42456b;
                io.sentry.clientreport.b bVar2 = (io.sentry.clientreport.b) this.f42457c;
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, V0.f48046d), 512);
                    try {
                        iSerializer5.b(bVar2, bufferedWriter);
                        byte[] byteArray5 = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray5;
                    } finally {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th10) {
                            th.addSuppressed(th10);
                        }
                    }
                } finally {
                }
            case 6:
                ISerializer iSerializer6 = (ISerializer) this.f42456b;
                o1 o1Var = (o1) this.f42457c;
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, V0.f48046d), 512);
                    try {
                        iSerializer6.b(o1Var, bufferedWriter);
                        byte[] byteArray6 = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray6;
                    } finally {
                    }
                } finally {
                }
            case 7:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) this.f42456b;
                Bitmap bitmap = (Bitmap) this.f42457c;
                ILogger logger = screenshotEventProcessor.f48214a.getLogger();
                byte[] bArr = null;
                if (!bitmap.isRecycled()) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream6);
                            bitmap.recycle();
                            if (byteArrayOutputStream6.size() <= 0) {
                                logger.n(SentryLevel.DEBUG, "Screenshot is 0 bytes, not attaching the image.", new Object[0]);
                                byteArrayOutputStream6.close();
                            } else {
                                byte[] byteArray7 = byteArrayOutputStream6.toByteArray();
                                byteArrayOutputStream6.close();
                                bArr = byteArray7;
                            }
                        } finally {
                        }
                    } catch (Throwable th11) {
                        logger.j(SentryLevel.ERROR, "Compressing bitmap failed.", th11);
                    }
                }
                return bArr;
            default:
                ContentResolver contentResolver = (ContentResolver) this.f42456b;
                Uri uri = (Uri) this.f42457c;
                long maxAttachmentSize = Sentry.getCurrentScopes().getOptions().getMaxAttachmentSize();
                InputStream openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream != null) {
                    return io.sentry.util.a.j(openInputStream, maxAttachmentSize);
                }
                throw new IOException(AbstractC0032a.e(uri, "Unable to open image attachment: "));
        }
    }
}
