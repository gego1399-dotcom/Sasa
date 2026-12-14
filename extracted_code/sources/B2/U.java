package b2;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class U extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22693c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f22694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(X x10, int i10) {
        super(0);
        this.f22693c = i10;
        this.f22694d = x10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        switch (this.f22693c) {
            case 0:
                X x10 = this.f22694d;
                File file = new File(x10.f22705b.getAbsolutePath() + x10.f22708e);
                X.f(x10, file);
                return file;
            case 1:
                System.loadLibrary("datastore_shared_counter");
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open((File) new U(this.f22694d, 0).invoke(), 939524096);
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = null;
                }
                try {
                    int fd2 = parcelFileDescriptor.getFd();
                    NativeSharedCounter nativeSharedCounter = e0.f22729b;
                    if (nativeSharedCounter.nativeTruncateFile(fd2) != 0) {
                        throw new IOException("Failed to truncate counter file");
                    }
                    long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd2);
                    if (nativeCreateSharedCounter < 0) {
                        throw new IOException("Failed to mmap counter file");
                    }
                    e0 e0Var = new e0(nativeCreateSharedCounter);
                    parcelFileDescriptor.close();
                    return e0Var;
                } catch (Throwable th3) {
                    th = th3;
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    throw th;
                }
            default:
                X x11 = this.f22694d;
                File file2 = new File(x11.f22705b.getAbsolutePath() + x11.f22707d);
                X.f(x11, file2);
                return file2;
        }
    }
}
