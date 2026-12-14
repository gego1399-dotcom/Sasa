package io.sentry;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public final /* synthetic */ class S0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47928a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f47929b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ISerializer f47930c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f47931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f47932e;

    public /* synthetic */ S0(Attachment attachment, long j10, ISerializer iSerializer, ILogger iLogger) {
        this.f47931d = attachment;
        this.f47929b = j10;
        this.f47930c = iSerializer;
        this.f47932e = iLogger;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ByteArrayOutputStream byteArrayOutputStream;
        int i10 = this.f47928a;
        Object obj = this.f47932e;
        ISerializer iSerializer = this.f47930c;
        long j10 = this.f47929b;
        Object obj2 = this.f47931d;
        switch (i10) {
            case 0:
                File file = (File) obj2;
                ProfilingTraceData profilingTraceData = (ProfilingTraceData) obj;
                if (!file.exists()) {
                    throw new io.sentry.exception.c(A.B.m("Dropping profiling trace data, because the file '", file.getName(), "' doesn't exists"));
                }
                String b7 = io.sentry.vendor.a.b(io.sentry.util.a.n(j10, file.getPath()));
                if (b7.isEmpty()) {
                    throw new io.sentry.exception.c("Profiling trace file is empty");
                }
                profilingTraceData.f47884B = b7;
                try {
                    profilingTraceData.f47897l = (List) profilingTraceData.f47887b.call();
                } catch (Throwable unused) {
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, V0.f48046d), 512);
                            try {
                                iSerializer.b(profilingTraceData, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream2.close();
                                return byteArray;
                            } finally {
                            }
                        } catch (Throwable th2) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IOException e10) {
                        throw new io.sentry.exception.c("Failed to serialize profiling trace data\n" + e10.getMessage());
                    }
                } finally {
                    file.delete();
                }
            default:
                Attachment attachment = (Attachment) obj2;
                ILogger iLogger = (ILogger) obj;
                byte[] bArr = attachment.f47744a;
                String str = attachment.f47747d;
                if (bArr == null) {
                    io.sentry.protocol.z zVar = attachment.f47745b;
                    if (zVar == null) {
                        Callable callable = attachment.f47746c;
                        if (callable != null && (bArr = (byte[]) callable.call()) != null) {
                            V0.a(str, bArr.length, j10);
                        }
                        throw new io.sentry.exception.c(A.B.m("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                    }
                    Charset charset = io.sentry.util.e.f49596a;
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Throwable th4) {
                        iLogger.j(SentryLevel.ERROR, "Could not serialize serializable", th4);
                        bArr = null;
                    }
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, io.sentry.util.e.f49596a));
                        try {
                            iSerializer.b(zVar, bufferedWriter2);
                            bArr = byteArrayOutputStream.toByteArray();
                            bufferedWriter2.close();
                            byteArrayOutputStream.close();
                            if (bArr != null) {
                                V0.a(str, bArr.length, j10);
                            }
                            throw new io.sentry.exception.c(A.B.m("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                        } finally {
                        }
                    } finally {
                    }
                }
                V0.a(str, bArr.length, j10);
                return bArr;
        }
    }

    public /* synthetic */ S0(File file, long j10, ProfilingTraceData profilingTraceData, ISerializer iSerializer) {
        this.f47931d = file;
        this.f47929b = j10;
        this.f47932e = profilingTraceData;
        this.f47930c = iSerializer;
    }
}
