package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class W7 implements InterfaceC2312t8 {

    /* renamed from: a, reason: collision with root package name */
    public final W7 f30058a;

    /* renamed from: b, reason: collision with root package name */
    public final UUID f30059b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30060c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30061d;

    /* renamed from: e, reason: collision with root package name */
    public Thread f30062e;

    public W7(String str, W7 w72, C2302s8 c2302s8) {
        str.getClass();
        this.f30061d = str;
        this.f30058a = w72;
        this.f30059b = w72.f30059b;
        this.f30060c = w72.f30060c;
        this.f30062e = Thread.currentThread();
    }

    public static String a(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C2302s8 c2 = AbstractC2173f8.c();
        InterfaceC2312t8 interfaceC2312t8 = c2.f30425b;
        String str = this.f30061d;
        if (interfaceC2312t8 == null) {
            throw new C2153d8(Rh.C.u(new StringBuilder(String.valueOf(str).length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == interfaceC2312t8) {
            AbstractC2173f8.b(c2, ((W7) interfaceC2312t8).f30058a);
            this.f30062e = null;
            return;
        }
        String str2 = ((W7) interfaceC2312t8).f30061d;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length() + 1);
        A.B.z(sb2, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb2.append(".");
        throw new C2163e8(sb2.toString());
    }

    public final String toString() {
        String str;
        AtomicReference atomicReference = AbstractC2173f8.f30202a;
        W7 w72 = this;
        int i10 = 0;
        int i11 = 0;
        while (w72 != null) {
            i10++;
            i11 += w72.f30061d.length();
            w72 = w72.f30058a;
            if (w72 != null) {
                i11 += 4;
            }
        }
        if (i10 > 250) {
            String[] strArr = new String[i10];
            W7 w73 = this;
            for (int i12 = i10 - 1; i12 >= 0; i12--) {
                strArr[i12] = w73.f30061d;
                w73 = w73.f30058a;
            }
            Ll.g a2 = hd.N.a();
            cc.i it = hd.S.B(strArr).iterator();
            int i13 = 0;
            while (it.hasNext()) {
                a2.g(it.next(), Integer.valueOf(i13));
                i13++;
            }
            hd.q0 d7 = a2.d(true);
            int i14 = d7.f46324f;
            int i15 = i10 >> 2;
            D2.j jVar = null;
            if (i14 <= i15) {
                int[] iArr = new int[i10 + 1];
                for (int i16 = 0; i16 < i10; i16++) {
                    iArr[i16] = ((Integer) d7.get(strArr[i16])).intValue();
                }
                iArr[i10] = i14;
                D2.j j10 = ci.U0.g(iArr).j();
                if ((j10.f3177b - j10.f3176a) * j10.f3178c >= i15) {
                    jVar = j10;
                }
            }
            str = "";
            if (jVar != null) {
                int i17 = jVar.f3176a;
                String concat = i17 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i17))).concat(" -> ") : "";
                int i18 = jVar.f3177b;
                int i19 = jVar.f3178c;
                int i20 = ((i18 - i17) * i19) + i17;
                str = i20 < i10 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i20, i10)))) : "";
                String join = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i17, i18));
                Locale locale = Locale.US;
                str = concat + "{" + join + "}x" + i19 + str;
            }
            if (!str.isEmpty()) {
                return str;
            }
        }
        char[] cArr = new char[i11];
        W7 w74 = this;
        while (w74 != null) {
            String str2 = w74.f30061d;
            i11 -= str2.length();
            str2.getChars(0, str2.length(), cArr, i11);
            w74 = w74.f30058a;
            if (w74 != null) {
                i11 -= 4;
                " -> ".getChars(0, 4, cArr, i11);
            }
        }
        return new String(cArr);
    }

    public W7(String str, UUID uuid, String str2, C2302s8 c2302s8) {
        str.getClass();
        this.f30061d = str;
        this.f30058a = null;
        this.f30059b = uuid;
        this.f30060c = str2;
        c2302s8.getClass();
        this.f30062e = Thread.currentThread();
    }
}
