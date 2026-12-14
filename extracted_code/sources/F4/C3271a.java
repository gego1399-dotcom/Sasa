package f4;

import android.content.res.AssetManager;
import android.media.AudioRecord;
import android.os.Build;
import com.huawei.hms.adapter.internal.AvailableCode;
import e.l;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.C4043c;
import kg.C4044d;
import kg.EnumC4045e;
import kotlin.NoWhenBranchMatchedException;
import og.InterfaceC4519a;
import pg.C4587a;
import qg.C4663a;

/* renamed from: f4.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3271a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f44540a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f44541b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f44542c;

    /* renamed from: d, reason: collision with root package name */
    public Object f44543d;

    /* renamed from: e, reason: collision with root package name */
    public Object f44544e;

    /* renamed from: f, reason: collision with root package name */
    public Serializable f44545f;

    /* renamed from: g, reason: collision with root package name */
    public final Serializable f44546g;

    /* renamed from: h, reason: collision with root package name */
    public final Serializable f44547h;

    /* renamed from: i, reason: collision with root package name */
    public Object f44548i;

    public C3271a(C4044d c4044d, C4663a c4663a) {
        this.f44541b = c4044d;
        this.f44542c = c4663a;
        this.f44545f = new AtomicBoolean(false);
        this.f44546g = new AtomicBoolean(false);
        this.f44547h = new Semaphore(0);
        this.f44548i = Executors.newSingleThreadExecutor();
    }

    public boolean a() {
        File file = (File) this.f44546g;
        if (((byte[]) this.f44544e) == null) {
            f(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    f(4, null);
                    return false;
                }
            } catch (IOException unused) {
                f(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            f(4, null);
            return false;
        }
        this.f44540a = true;
        return true;
    }

    public boolean b() {
        return ((InterfaceC4519a) this.f44544e) != null && ((AtomicBoolean) this.f44545f).get();
    }

    public FileInputStream c(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f4.C3271a d() {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3271a.d():f4.a");
    }

    public void e() {
        ((AtomicBoolean) this.f44545f).set(true);
        ((AtomicBoolean) this.f44546g).set(false);
        ((Semaphore) this.f44547h).release();
        ((C4663a) this.f44542c).f54393a.a(EnumC4045e.f50701c);
    }

    public void f(int i10, Serializable serializable) {
        ((Executor) this.f44542c).execute(new l(this, i10, serializable, 2));
    }

    public kotlin.jvm.internal.k g() {
        switch (((C4044d) this.f44541b).f50699r.ordinal()) {
            case 0:
            case 1:
            case 2:
                C4587a c4587a = new C4587a();
                c4587a.f53967a = 44100;
                c4587a.f53968b = 2;
                c4587a.f53969c = 2;
                return c4587a;
            case 3:
                return new pg.b(0);
            case 4:
                return new pg.b(1);
            case 5:
                return new pg.b(2);
            case 6:
                return new pg.c();
            case 7:
                return new pg.b(3);
            case 8:
                return new pg.d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public void h() {
        C4663a c4663a = (C4663a) this.f44542c;
        try {
            try {
                C4043c c4043c = (C4043c) this.f44543d;
                if (c4043c != null) {
                    AudioRecord audioRecord = c4043c.f50678a;
                    try {
                        if (audioRecord.getRecordingState() == 3) {
                            audioRecord.stop();
                        }
                    } catch (IllegalStateException unused) {
                    }
                }
                C4043c c4043c2 = (C4043c) this.f44543d;
                if (c4043c2 != null) {
                    c4043c2.b();
                }
                this.f44543d = null;
                InterfaceC4519a interfaceC4519a = (InterfaceC4519a) this.f44544e;
                if (interfaceC4519a != null) {
                    interfaceC4519a.a();
                }
                this.f44544e = null;
                if (this.f44540a) {
                    Cm.l.u(((C4044d) this.f44541b).f50684a);
                }
            } catch (Throwable th2) {
                c4663a.i();
                throw th2;
            }
        } catch (Exception e10) {
            c4663a.h(e10);
        }
        c4663a.i();
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [byte[], java.io.Serializable] */
    public void i() {
        ByteArrayOutputStream byteArrayOutputStream;
        InterfaceC3273c interfaceC3273c = (InterfaceC3273c) this.f44543d;
        C3272b[] c3272bArr = (C3272b[]) this.f44548i;
        byte[] bArr = (byte[]) this.f44544e;
        if (c3272bArr == null || bArr == null) {
            return;
        }
        if (!this.f44540a) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(AbstractC3277g.f44560a);
                byteArrayOutputStream.write(bArr);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            interfaceC3273c.d(7, e10);
        } catch (IllegalStateException e11) {
            interfaceC3273c.d(8, e11);
        }
        if (AbstractC3277g.o(byteArrayOutputStream, bArr, c3272bArr)) {
            this.f44545f = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f44548i = null;
        } else {
            interfaceC3273c.d(5, null);
            this.f44548i = null;
            byteArrayOutputStream.close();
        }
    }

    public boolean j() {
        byte[] bArr = (byte[]) this.f44545f;
        if (bArr != null) {
            if (!this.f44540a) {
                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            }
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream((File) this.f44546g);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                FileLock tryLock = channel.tryLock();
                                if (tryLock != null) {
                                    try {
                                        if (tryLock.isValid()) {
                                            byte[] bArr2 = new byte[512];
                                            while (true) {
                                                int read = byteArrayInputStream.read(bArr2);
                                                if (read <= 0) {
                                                    f(1, null);
                                                    tryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    return true;
                                                }
                                                fileOutputStream.write(bArr2, 0, read);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (FileNotFoundException e10) {
                    f(6, e10);
                    return false;
                } catch (IOException e11) {
                    f(7, e11);
                    return false;
                }
            } finally {
                this.f44545f = null;
                this.f44548i = null;
            }
        }
        return false;
    }

    public C3271a(AssetManager assetManager, Executor executor, InterfaceC3273c interfaceC3273c, String str, File file) {
        byte[] bArr;
        this.f44540a = false;
        this.f44541b = assetManager;
        this.f44542c = executor;
        this.f44543d = interfaceC3273c;
        this.f44547h = str;
        this.f44546g = file;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            bArr = AbstractC3277g.f44562c;
        } else {
            switch (i10) {
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    bArr = AbstractC3277g.f44565f;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    bArr = AbstractC3277g.f44564e;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    bArr = AbstractC3277g.f44563d;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.f44544e = bArr;
    }
}
