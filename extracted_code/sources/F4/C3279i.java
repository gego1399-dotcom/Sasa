package f4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* renamed from: f4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3279i {

    /* renamed from: a, reason: collision with root package name */
    public final int f44569a;

    /* renamed from: b, reason: collision with root package name */
    public final int f44570b;

    /* renamed from: c, reason: collision with root package name */
    public final long f44571c;

    /* renamed from: d, reason: collision with root package name */
    public final long f44572d;

    public C3279i(int i10, int i11, long j10, long j11) {
        this.f44569a = i10;
        this.f44570b = i11;
        this.f44571c = j10;
        this.f44572d = j11;
    }

    public static C3279i a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C3279i c3279i = new C3279i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c3279i;
        } finally {
        }
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f44569a);
            dataOutputStream.writeInt(this.f44570b);
            dataOutputStream.writeLong(this.f44571c);
            dataOutputStream.writeLong(this.f44572d);
            dataOutputStream.close();
        } catch (Throwable th2) {
            try {
                dataOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C3279i)) {
            C3279i c3279i = (C3279i) obj;
            if (this.f44570b == c3279i.f44570b && this.f44571c == c3279i.f44571c && this.f44569a == c3279i.f44569a && this.f44572d == c3279i.f44572d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f44570b), Long.valueOf(this.f44571c), Integer.valueOf(this.f44569a), Long.valueOf(this.f44572d));
    }
}
