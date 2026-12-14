package io.sentry;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final /* synthetic */ class R0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47919a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ISerializer f47920b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ProfileChunk f47921c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f47922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f47923e;

    public /* synthetic */ R0(ISerializer iSerializer, ProfileChunk profileChunk, AtomicReference atomicReference, File file) {
        this.f47920b = iSerializer;
        this.f47921c = profileChunk;
        this.f47923e = atomicReference;
        this.f47922d = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File file;
        switch (this.f47919a) {
            case 0:
                IProfileConverter iProfileConverter = (IProfileConverter) this.f47923e;
                ISerializer iSerializer = this.f47920b;
                file = this.f47922d;
                ProfileChunk profileChunk = this.f47921c;
                if (file != null) {
                    if (!file.exists()) {
                        throw new io.sentry.exception.c(A.B.m("Dropping profile chunk, because the file '", file.getName(), "' doesn't exists"));
                    }
                    if (!SentryBaseEvent.DEFAULT_PLATFORM.equals(profileChunk.f47875f)) {
                        String b7 = io.sentry.vendor.a.b(io.sentry.util.a.n(52428800L, file.getPath()));
                        if (b7.isEmpty()) {
                            throw new io.sentry.exception.c("Profiling trace file is empty");
                        }
                        profileChunk.m = b7;
                    } else {
                        if (C3849d0.f49071a.equals(iProfileConverter)) {
                            throw new io.sentry.exception.c("No ProfileConverter available, dropping chunk.");
                        }
                        try {
                            file.getAbsolutePath();
                            profileChunk.n = iProfileConverter.a();
                        } catch (Exception e10) {
                            throw new io.sentry.exception.c("Profile conversion failed", e10);
                        }
                    }
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, V0.f48046d), 512);
                            try {
                                iSerializer.b(profileChunk, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                return byteArray;
                            } finally {
                            }
                        } catch (Throwable th2) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IOException e11) {
                        throw new io.sentry.exception.c("Failed to serialize profile chunk\n" + e11.getMessage());
                    }
                } finally {
                    if (file != null) {
                    }
                }
            default:
                ISerializer iSerializer2 = this.f47920b;
                ProfileChunk profileChunk2 = this.f47921c;
                AtomicReference atomicReference = (AtomicReference) this.f47923e;
                file = this.f47922d;
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, V0.f48046d));
                        try {
                            iSerializer2.b(profileChunk2, bufferedWriter2);
                            bufferedWriter2.flush();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            atomicReference.set(Integer.valueOf(byteArray2.length));
                            bufferedWriter2.close();
                            byteArrayOutputStream2.close();
                            try {
                                try {
                                    byte[] n = io.sentry.util.a.n(52428800L, file.getPath());
                                    file.delete();
                                    byte[] bArr = new byte[byteArray2.length + n.length];
                                    System.arraycopy(byteArray2, 0, bArr, 0, byteArray2.length);
                                    System.arraycopy(n, 0, bArr, byteArray2.length, n.length);
                                    return bArr;
                                } catch (IOException e12) {
                                    throw new io.sentry.exception.c("Failed to read perfetto trace file\n" + e12.getMessage());
                                }
                            } finally {
                                file.delete();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (IOException e13) {
                    throw new io.sentry.exception.c(Rh.C.p("Failed to serialize perfetto profile chunk\n", e13.getMessage()));
                }
        }
    }

    public /* synthetic */ R0(File file, ProfileChunk profileChunk, IProfileConverter iProfileConverter, ISerializer iSerializer) {
        this.f47922d = file;
        this.f47921c = profileChunk;
        this.f47923e = iProfileConverter;
        this.f47920b = iSerializer;
    }
}
