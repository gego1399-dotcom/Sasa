package org.mp4parser.boxes.microsoft;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Vector;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f53693a;

    /* renamed from: b, reason: collision with root package name */
    public String f53694b;

    /* renamed from: c, reason: collision with root package name */
    public final Vector f53695c;

    public a() {
        this.f53695c = new Vector();
    }

    public static void a(a aVar, ByteBuffer byteBuffer) {
        String readAsciiString;
        String readUtf16String;
        long filetimeToMillis;
        aVar.f53693a = byteBuffer.getInt();
        readAsciiString = XtraBox.readAsciiString(byteBuffer, byteBuffer.getInt());
        aVar.f53694b = readAsciiString;
        int i10 = byteBuffer.getInt();
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar = new b();
            int i12 = byteBuffer.getInt() - 6;
            bVar.f53696a = byteBuffer.getShort();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            int i13 = bVar.f53696a;
            if (i13 == 8) {
                readUtf16String = XtraBox.readUtf16String(byteBuffer, i12);
                bVar.f53697b = readUtf16String;
            } else if (i13 == 19) {
                bVar.f53698c = byteBuffer.getLong();
            } else if (i13 != 21) {
                byte[] bArr = new byte[i12];
                bVar.f53699d = bArr;
                byteBuffer.get(bArr);
            } else {
                filetimeToMillis = XtraBox.filetimeToMillis(byteBuffer.getLong());
                bVar.f53700e = new Date(filetimeToMillis);
            }
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
            aVar.f53695c.addElement(bVar);
        }
        if (aVar.f53693a == aVar.b()) {
            return;
        }
        throw new RuntimeException("Improperly handled Xtra tag: Sizes don't match ( " + aVar.f53693a + "/" + aVar.b() + ") on " + aVar.f53694b);
    }

    public final int b() {
        int length = this.f53694b.length() + 12;
        int i10 = 0;
        while (true) {
            Vector vector = this.f53695c;
            if (i10 >= vector.size()) {
                return length;
            }
            length += ((b) vector.elementAt(i10)).a();
            i10++;
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53694b);
        stringBuffer.append(" [");
        stringBuffer.append(this.f53693a);
        stringBuffer.append("/");
        Vector vector = this.f53695c;
        stringBuffer.append(vector.size());
        stringBuffer.append("]:\n");
        for (int i10 = 0; i10 < vector.size(); i10++) {
            stringBuffer.append("  ");
            stringBuffer.append(((b) vector.elementAt(i10)).toString());
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    public a(String str) {
        this();
        this.f53694b = str;
    }
}
