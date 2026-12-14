package W2;

import android.os.Handler;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z implements g3.l {

    /* renamed from: a, reason: collision with root package name */
    public final DataInputStream f17449a;

    /* renamed from: b, reason: collision with root package name */
    public final S2.f f17450b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f17451c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f17452d;

    public z(A a2, InputStream inputStream) {
        this.f17452d = a2;
        this.f17449a = new DataInputStream(inputStream);
        S2.f fVar = new S2.f();
        fVar.f14936c = new ArrayList();
        fVar.f14934a = 1;
        this.f17450b = fVar;
    }

    @Override // g3.l
    public final void b() {
        String str;
        while (!this.f17451c) {
            byte readByte = this.f17449a.readByte();
            if (readByte == 36) {
                int readUnsignedByte = this.f17449a.readUnsignedByte();
                int readUnsignedShort = this.f17449a.readUnsignedShort();
                byte[] bArr = new byte[readUnsignedShort];
                this.f17449a.readFully(bArr, 0, readUnsignedShort);
                I i10 = (I) this.f17452d.f17250c.get(Integer.valueOf(readUnsignedByte));
                if (i10 != null && !this.f17452d.f17253f) {
                    i10.f17301e.add(bArr);
                }
            } else if (this.f17452d.f17253f) {
                continue;
            } else {
                Ve.a aVar = this.f17452d.f17248a;
                S2.f fVar = this.f17450b;
                DataInputStream dataInputStream = this.f17449a;
                fVar.getClass();
                hd.J a2 = fVar.a(S2.f.f(readByte, dataInputStream));
                while (a2 == null) {
                    if (fVar.f14934a == 3) {
                        long j10 = fVar.f14935b;
                        if (j10 <= 0) {
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        int R5 = androidx.room.I.R(j10);
                        P4.y.x(R5 != -1);
                        byte[] bArr2 = new byte[R5];
                        dataInputStream.readFully(bArr2, 0, R5);
                        ArrayList arrayList = (ArrayList) fVar.f14936c;
                        P4.y.x(fVar.f14934a == 3);
                        if (R5 > 0) {
                            int i11 = R5 - 1;
                            if (bArr2[i11] == 10) {
                                if (R5 > 1) {
                                    int i12 = R5 - 2;
                                    if (bArr2[i12] == 13) {
                                        str = new String(bArr2, 0, i12, A.f17247g);
                                        arrayList.add(str);
                                        a2 = hd.J.D(arrayList);
                                        ((ArrayList) fVar.f14936c).clear();
                                        fVar.f14934a = 1;
                                        fVar.f14935b = 0L;
                                    }
                                }
                                str = new String(bArr2, 0, i11, A.f17247g);
                                arrayList.add(str);
                                a2 = hd.J.D(arrayList);
                                ((ArrayList) fVar.f14936c).clear();
                                fVar.f14934a = 1;
                                fVar.f14935b = 0L;
                            }
                        }
                        throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                    }
                    a2 = fVar.a(S2.f.f(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) aVar.f17033b).post(new T2.p(6, aVar, a2));
            }
        }
    }

    @Override // g3.l
    public final void k() {
        this.f17451c = true;
    }
}
