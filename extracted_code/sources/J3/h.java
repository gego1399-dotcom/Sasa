package J3;

import B.a1;
import C2.AbstractC0209b;
import C2.InterfaceC0214g;
import C2.P;
import C2.x;
import C2.y;
import H3.l;
import H3.m;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import hd.F;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class h implements m {

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f8236h = {0, 7, 8, 15};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f8237i = {0, 119, -120, -1};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f8238j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f8239a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f8240b;

    /* renamed from: c, reason: collision with root package name */
    public final Canvas f8241c;

    /* renamed from: d, reason: collision with root package name */
    public final b f8242d;

    /* renamed from: e, reason: collision with root package name */
    public final a f8243e;

    /* renamed from: f, reason: collision with root package name */
    public final g f8244f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f8245g;

    public h(List list) {
        y yVar = new y((byte[]) list.get(0));
        int G5 = yVar.G();
        int G10 = yVar.G();
        Paint paint = new Paint();
        this.f8239a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f8240b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f8241c = new Canvas();
        this.f8242d = new b(719, 575, 0, 719, 0, 575);
        this.f8243e = new a(0, new int[]{0, -1, -16777216, -8421505}, b(), c());
        this.f8244f = new g(G5, G10);
    }

    public static byte[] a(int i10, int i11, x xVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) xVar.i(i11);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = d(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = d(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = d(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = d(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = d(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = d(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = d(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int d(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0203 A[LOOP:3: B:86:0x0156->B:98:0x0203, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(byte[] r21, int[] r22, int r23, int r24, int r25, android.graphics.Paint r26, android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J3.h.e(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static a f(x xVar, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 8;
        int i17 = xVar.i(8);
        xVar.t(8);
        int i18 = 2;
        int i19 = i10 - 2;
        int i20 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] b7 = b();
        int[] c2 = c();
        while (i19 > 0) {
            int i21 = xVar.i(i16);
            int i22 = xVar.i(i16);
            int[] iArr2 = (i22 & 128) != 0 ? iArr : (i22 & 64) != 0 ? b7 : c2;
            if ((i22 & 1) != 0) {
                i14 = xVar.i(i16);
                i15 = xVar.i(i16);
                i11 = xVar.i(i16);
                i13 = xVar.i(i16);
                i12 = i19 - 6;
            } else {
                int i23 = xVar.i(6) << i18;
                int i24 = xVar.i(4) << 4;
                i11 = xVar.i(4) << 4;
                i12 = i19 - 4;
                i13 = xVar.i(i18) << 6;
                i14 = i23;
                i15 = i24;
            }
            if (i14 == 0) {
                i15 = i20;
                i11 = i15;
                i13 = 255;
            }
            double d7 = i14;
            double d8 = i15 - 128;
            double d10 = i11 - 128;
            iArr2[i21] = d((byte) (255 - (i13 & 255)), P.j((int) ((1.402d * d8) + d7), 0, 255), P.j((int) ((d7 - (0.34414d * d10)) - (d8 * 0.71414d)), 0, 255), P.j((int) ((d10 * 1.772d) + d7), 0, 255));
            i19 = i12;
            i20 = 0;
            i17 = i17;
            c2 = c2;
            i16 = 8;
            i18 = 2;
        }
        return new a(i17, iArr, b7, c2);
    }

    public static c g(x xVar) {
        byte[] bArr;
        int i10 = xVar.i(16);
        xVar.t(4);
        int i11 = xVar.i(2);
        boolean h6 = xVar.h();
        xVar.t(1);
        byte[] bArr2 = P.f2294b;
        if (i11 == 1) {
            xVar.t(xVar.i(8) * 16);
        } else if (i11 == 0) {
            int i12 = xVar.i(16);
            int i13 = xVar.i(16);
            if (i12 > 0) {
                bArr2 = new byte[i12];
                xVar.l(i12, bArr2);
            }
            if (i13 > 0) {
                bArr = new byte[i13];
                xVar.l(i13, bArr);
                return new c(i10, h6, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(i10, h6, bArr2, bArr);
    }

    @Override // H3.m
    public final int H() {
        return 2;
    }

    @Override // H3.m
    public final void h(byte[] bArr, int i10, int i11, l lVar, InterfaceC0214g interfaceC0214g) {
        g gVar;
        boolean z5;
        H3.b bVar;
        char c2;
        char c4;
        char c10;
        int i12;
        ArrayList arrayList;
        int i13;
        b bVar2;
        g gVar2;
        e eVar;
        int i14;
        int i15;
        int i16;
        int i17;
        e eVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        x xVar = new x(i10 + i11, bArr);
        xVar.q(i10);
        while (true) {
            int b7 = xVar.b();
            gVar = this.f8244f;
            z5 = true;
            if (b7 >= 48 && xVar.i(8) == 15) {
                int i22 = xVar.i(8);
                int i23 = xVar.i(16);
                int i24 = xVar.i(16);
                int f6 = xVar.f() + i24;
                if (i24 * 8 > xVar.b()) {
                    AbstractC0209b.g("DvbParser", "Data field length exceeds limit");
                    xVar.t(xVar.b());
                } else {
                    switch (i22) {
                        case 16:
                            if (i23 == gVar.f8227a) {
                                a1 a1Var = gVar.f8235i;
                                xVar.i(8);
                                int i25 = xVar.i(4);
                                int i26 = xVar.i(2);
                                xVar.t(2);
                                int i27 = i24 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i27 > 0) {
                                    int i28 = xVar.i(8);
                                    xVar.t(8);
                                    i27 -= 6;
                                    sparseArray.put(i28, new d(xVar.i(16), xVar.i(16)));
                                }
                                a1 a1Var2 = new a1(sparseArray, i25, i26, 1);
                                if (i26 != 0) {
                                    gVar.f8235i = a1Var2;
                                    gVar.f8229c.clear();
                                    gVar.f8230d.clear();
                                    gVar.f8231e.clear();
                                    break;
                                } else if (a1Var != null && a1Var.f1118b != i25) {
                                    gVar.f8235i = a1Var2;
                                    break;
                                }
                            }
                            break;
                        case 17:
                            a1 a1Var3 = gVar.f8235i;
                            SparseArray sparseArray2 = gVar.f8229c;
                            if (i23 == gVar.f8227a && a1Var3 != null) {
                                int i29 = xVar.i(8);
                                xVar.t(4);
                                boolean h6 = xVar.h();
                                xVar.t(3);
                                int i30 = xVar.i(16);
                                int i31 = xVar.i(16);
                                xVar.i(3);
                                int i32 = xVar.i(3);
                                xVar.t(2);
                                int i33 = xVar.i(8);
                                int i34 = xVar.i(8);
                                int i35 = xVar.i(4);
                                int i36 = xVar.i(2);
                                xVar.t(2);
                                int i37 = i24 - 10;
                                SparseArray sparseArray3 = new SparseArray();
                                while (i37 > 0) {
                                    int i38 = xVar.i(16);
                                    int i39 = xVar.i(2);
                                    xVar.i(2);
                                    int i40 = xVar.i(12);
                                    xVar.t(4);
                                    int i41 = xVar.i(12);
                                    int i42 = i37 - 6;
                                    if (i39 == 1 || i39 == 2) {
                                        xVar.i(8);
                                        xVar.i(8);
                                        i37 -= 8;
                                    } else {
                                        i37 = i42;
                                    }
                                    sparseArray3.put(i38, new f(i40, i41));
                                }
                                e eVar3 = new e(i29, h6, i30, i31, i32, i33, i34, i35, i36, sparseArray3);
                                if (a1Var3.f1119c == 0 && (eVar2 = (e) sparseArray2.get(i29)) != null) {
                                    SparseArray sparseArray4 = eVar2.f8224j;
                                    for (int i43 = 0; i43 < sparseArray4.size(); i43++) {
                                        eVar3.f8224j.put(sparseArray4.keyAt(i43), (f) sparseArray4.valueAt(i43));
                                    }
                                }
                                sparseArray2.put(eVar3.f8215a, eVar3);
                                break;
                            }
                            break;
                        case 18:
                            if (i23 == gVar.f8227a) {
                                a f10 = f(xVar, i24);
                                gVar.f8230d.put(f10.f8199a, f10);
                                break;
                            } else if (i23 == gVar.f8228b) {
                                a f11 = f(xVar, i24);
                                gVar.f8232f.put(f11.f8199a, f11);
                                break;
                            }
                            break;
                        case 19:
                            if (i23 == gVar.f8227a) {
                                c g8 = g(xVar);
                                gVar.f8231e.put(g8.f8209a, g8);
                                break;
                            } else if (i23 == gVar.f8228b) {
                                c g9 = g(xVar);
                                gVar.f8233g.put(g9.f8209a, g9);
                                break;
                            }
                            break;
                        case 20:
                            if (i23 == gVar.f8227a) {
                                xVar.t(4);
                                boolean h10 = xVar.h();
                                xVar.t(3);
                                int i44 = xVar.i(16);
                                int i45 = xVar.i(16);
                                if (h10) {
                                    int i46 = xVar.i(16);
                                    i18 = xVar.i(16);
                                    i21 = xVar.i(16);
                                    i19 = xVar.i(16);
                                    i20 = i46;
                                } else {
                                    i18 = i44;
                                    i19 = i45;
                                    i20 = 0;
                                    i21 = 0;
                                }
                                gVar.f8234h = new b(i44, i45, i20, i18, i21, i19);
                                break;
                            }
                            break;
                    }
                    xVar.u(f6 - xVar.f());
                }
            }
        }
        a1 a1Var4 = gVar.f8235i;
        if (a1Var4 == null) {
            F f12 = J.f46228b;
            bVar = new H3.b(l0.f46302e, -9223372036854775807L, -9223372036854775807L);
        } else {
            b bVar3 = gVar.f8234h;
            if (bVar3 == null) {
                bVar3 = this.f8242d;
            }
            Bitmap bitmap = this.f8245g;
            Canvas canvas = this.f8241c;
            if (bitmap == null || bVar3.f8203a + 1 != bitmap.getWidth() || bVar3.f8204b + 1 != this.f8245g.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(bVar3.f8203a + 1, bVar3.f8204b + 1, Bitmap.Config.ARGB_8888);
                this.f8245g = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray5 = (SparseArray) a1Var4.f1120d;
            int i47 = 0;
            while (i47 < sparseArray5.size()) {
                canvas.save();
                d dVar = (d) sparseArray5.valueAt(i47);
                e eVar4 = (e) gVar.f8229c.get(sparseArray5.keyAt(i47));
                int i48 = dVar.f8213a + bVar3.f8205c;
                int i49 = dVar.f8214b + bVar3.f8207e;
                int i50 = eVar4.f8217c;
                int i51 = eVar4.f8220f;
                int i52 = eVar4.f8218d;
                boolean z6 = z5;
                int i53 = i48 + i50;
                int i54 = i49 + i52;
                SparseArray sparseArray6 = sparseArray5;
                canvas.clipRect(i48, i49, Math.min(i53, bVar3.f8206d), Math.min(i54, bVar3.f8208f));
                a aVar = (a) gVar.f8230d.get(i51);
                if (aVar == null && (aVar = (a) gVar.f8232f.get(i51)) == null) {
                    aVar = this.f8243e;
                }
                SparseArray sparseArray7 = eVar4.f8224j;
                int i55 = i47;
                int i56 = 0;
                while (i56 < sparseArray7.size()) {
                    int keyAt = sparseArray7.keyAt(i56);
                    SparseArray sparseArray8 = sparseArray7;
                    f fVar = (f) sparseArray7.valueAt(i56);
                    int i57 = i49;
                    c cVar = (c) gVar.f8231e.get(keyAt);
                    if (cVar == null) {
                        cVar = (c) gVar.f8233g.get(keyAt);
                    }
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        Paint paint = cVar2.f8210b ? null : this.f8239a;
                        int i58 = i48;
                        int i59 = eVar4.f8219e;
                        gVar2 = gVar;
                        int i60 = i58 + fVar.f8225a;
                        int i61 = i57 + fVar.f8226b;
                        int i62 = i52;
                        Paint paint2 = paint;
                        bVar2 = bVar3;
                        i15 = i50;
                        i14 = i58;
                        arrayList = arrayList2;
                        i13 = i57;
                        e eVar5 = eVar4;
                        int[] iArr = i59 == 3 ? aVar.f8202d : i59 == 2 ? aVar.f8201c : aVar.f8200b;
                        eVar = eVar5;
                        i16 = i56;
                        i17 = i62;
                        e(cVar2.f8211c, iArr, i59, i60, i61, paint2, canvas);
                        e(cVar2.f8212d, iArr, i59, i60, i61 + 1, paint2, canvas);
                    } else {
                        arrayList = arrayList2;
                        i13 = i57;
                        bVar2 = bVar3;
                        gVar2 = gVar;
                        eVar = eVar4;
                        i14 = i48;
                        i15 = i50;
                        i16 = i56;
                        i17 = i52;
                    }
                    i56 = i16 + 1;
                    i50 = i15;
                    i49 = i13;
                    eVar4 = eVar;
                    i48 = i14;
                    arrayList2 = arrayList;
                    sparseArray7 = sparseArray8;
                    bVar3 = bVar2;
                    gVar = gVar2;
                    i52 = i17;
                }
                b bVar4 = bVar3;
                ArrayList arrayList3 = arrayList2;
                g gVar3 = gVar;
                int i63 = i49;
                e eVar6 = eVar4;
                int i64 = i48;
                int i65 = i50;
                int i66 = i52;
                if (eVar6.f8216b) {
                    int i67 = eVar6.f8219e;
                    if (i67 == 3) {
                        i12 = aVar.f8202d[eVar6.f8221g];
                        c10 = 2;
                    } else {
                        c10 = 2;
                        i12 = i67 == 2 ? aVar.f8201c[eVar6.f8222h] : aVar.f8200b[eVar6.f8223i];
                    }
                    Paint paint3 = this.f8240b;
                    paint3.setColor(i12);
                    c2 = c10;
                    c4 = 3;
                    canvas.drawRect(i64, i63, i53, i54, paint3);
                } else {
                    c2 = 2;
                    c4 = 3;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap(this.f8245g, i64, i63, i65, i66);
                float f13 = bVar4.f8203a;
                float f14 = bVar4.f8204b;
                arrayList3.add(new B2.b(null, null, null, createBitmap2, i63 / f14, 0, 0, i64 / f13, 0, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, i65 / f13, i66 / f14, false, -16777216, LinearLayoutManager.INVALID_OFFSET, BitmapDescriptorFactory.HUE_RED, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i47 = i55 + 1;
                z5 = z6;
                bVar3 = bVar4;
                arrayList2 = arrayList3;
                gVar = gVar3;
                sparseArray5 = sparseArray6;
            }
            bVar = new H3.b(arrayList2, -9223372036854775807L, -9223372036854775807L);
        }
        interfaceC0214g.accept(bVar);
    }

    @Override // H3.m
    public final void reset() {
        g gVar = this.f8244f;
        gVar.f8229c.clear();
        gVar.f8230d.clear();
        gVar.f8231e.clear();
        gVar.f8232f.clear();
        gVar.f8233g.clear();
        gVar.f8234h = null;
        gVar.f8235i = null;
    }
}
