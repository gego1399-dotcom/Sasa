package S2;

import P4.y;
import W2.A;
import W2.B;
import android.graphics.Bitmap;
import hd.J;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import z2.F;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f14934a;

    /* renamed from: b, reason: collision with root package name */
    public long f14935b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14936c;

    public f(int i10, URL url, long j10) {
        this.f14934a = i10;
        this.f14936c = url;
        this.f14935b = j10;
    }

    public static byte[] f(byte b7, DataInputStream dataInputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b7, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte readByte = dataInputStream.readByte();
            bArr[1] = readByte;
            byteArrayOutputStream.write(readByte);
        }
    }

    public J a(byte[] bArr) {
        long j10;
        ArrayList arrayList = (ArrayList) this.f14936c;
        y.k(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, A.f17247g);
        arrayList.add(str);
        int i10 = this.f14934a;
        if (i10 == 1) {
            if (!B.f17254a.matcher(str).matches() && !B.f17255b.matcher(str).matches()) {
                return null;
            }
            this.f14934a = 2;
            return null;
        }
        if (i10 != 2) {
            throw new IllegalStateException();
        }
        try {
            Matcher matcher = B.f17256c.matcher(str);
            if (matcher.find()) {
                String group = matcher.group(1);
                group.getClass();
                j10 = Long.parseLong(group);
            } else {
                j10 = -1;
            }
            if (j10 != -1) {
                this.f14935b = j10;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f14935b > 0) {
                this.f14934a = 3;
                return null;
            }
            J D10 = J.D(arrayList);
            arrayList.clear();
            this.f14934a = 1;
            this.f14935b = 0L;
            return D10;
        } catch (NumberFormatException e10) {
            throw F.b(str, e10);
        }
    }

    public long b() {
        return this.f14935b;
    }

    public Bitmap c() {
        return (Bitmap) this.f14936c;
    }

    public int d() {
        return this.f14934a;
    }

    public boolean e() {
        return ((Bitmap) this.f14936c) != null;
    }

    public void g(Bitmap bitmap) {
        this.f14936c = bitmap;
    }

    public f(int i10, long j10) {
        this.f14934a = i10;
        this.f14935b = j10;
    }
}
