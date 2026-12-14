package u4;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: u4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4905a {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f55383e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f55384a;

    /* renamed from: b, reason: collision with root package name */
    public final File f55385b;

    /* renamed from: c, reason: collision with root package name */
    public final Lock f55386c;

    /* renamed from: d, reason: collision with root package name */
    public FileChannel f55387d;

    public C4905a(String str, File file, boolean z5) {
        Lock lock;
        this.f55384a = z5;
        this.f55385b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap hashMap = f55383e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f55386c = lock;
    }

    public final void a(boolean z5) {
        this.f55386c.lock();
        if (z5) {
            File file = this.f55385b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f55387d = channel;
            } catch (IOException e10) {
                this.f55387d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f55387d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f55386c.unlock();
    }
}
