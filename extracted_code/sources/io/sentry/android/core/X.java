package io.sentry.android.core;

import android.content.Context;
import com.adjust.sdk.Constants;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    public static String f48269a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f48270b = Charset.forName(Constants.ENCODING);

    /* renamed from: c, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48271c = new AutoClosableReentrantLock();

    public static String a(Context context) {
        AutoClosableReentrantLock autoClosableReentrantLock = f48271c;
        autoClosableReentrantLock.a();
        try {
            if (f48269a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    boolean exists = file.exists();
                    Charset charset = f48270b;
                    if (!exists) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            String e12 = androidx.room.I.e1();
                            fileOutputStream.write(e12.getBytes(charset));
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            f48269a = e12;
                            autoClosableReentrantLock.close();
                            return e12;
                        } finally {
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        byte[] bArr = new byte[(int) randomAccessFile.length()];
                        randomAccessFile.readFully(bArr);
                        String str = new String(bArr, charset);
                        randomAccessFile.close();
                        f48269a = str;
                    } finally {
                    }
                } catch (Throwable th2) {
                    throw new RuntimeException(th2);
                }
            }
            String str2 = f48269a;
            autoClosableReentrantLock.close();
            return str2;
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
