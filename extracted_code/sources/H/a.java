package H;

import A0.C0076u;
import android.os.Parcel;
import q1.v;
import q1.w;
import q1.x;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Parcel f6036a;

    public long a() {
        int i10 = C0076u.f327i;
        long readLong = this.f6036a.readLong();
        long j10 = 63 & readLong;
        return j10 < 16 ? readLong : (readLong & (-64)) | (j10 + 1);
    }

    public long b() {
        Parcel parcel = this.f6036a;
        byte readByte = parcel.readByte();
        long j10 = readByte == 1 ? 4294967296L : readByte == 2 ? 8589934592L : 0L;
        return x.a(j10, 0L) ? v.f54264c : w.l(parcel.readFloat(), j10);
    }

    public void c(byte b7) {
        this.f6036a.writeByte(b7);
    }

    public void d(float f6) {
        this.f6036a.writeFloat(f6);
    }

    public void e(long j10) {
        long b7 = v.b(j10);
        byte b8 = 0;
        if (!x.a(b7, 0L)) {
            if (x.a(b7, 4294967296L)) {
                b8 = 1;
            } else if (x.a(b7, 8589934592L)) {
                b8 = 2;
            }
        }
        c(b8);
        if (x.a(v.b(j10), 0L)) {
            return;
        }
        d(v.c(j10));
    }
}
