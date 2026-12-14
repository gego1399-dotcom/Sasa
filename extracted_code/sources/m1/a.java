package m1;

import A0.M;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import k1.C4000a;
import k1.b;
import kotlin.collections.CollectionsKt__IterablesKt;
import q1.InterfaceC4633e;
import q1.v;
import q1.x;

/* loaded from: classes3.dex */
public abstract class a {
    public static final float a(long j10, float f6, InterfaceC4633e interfaceC4633e) {
        float c2;
        long b7 = v.b(j10);
        if (x.a(b7, 4294967296L)) {
            if (interfaceC4633e.f0() <= 1.05d) {
                return interfaceC4633e.G(j10);
            }
            c2 = v.c(j10) / v.c(interfaceC4633e.s(f6));
        } else {
            if (!x.a(b7, 8589934592L)) {
                return Float.NaN;
            }
            c2 = v.c(j10);
        }
        return c2 * f6;
    }

    public static final void b(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            spannable.setSpan(new ForegroundColorSpan(M.y(j10)), i10, i11, 33);
        }
    }

    public static final void c(Spannable spannable, long j10, InterfaceC4633e interfaceC4633e, int i10, int i11) {
        long b7 = v.b(j10);
        if (x.a(b7, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(Mj.a.R(interfaceC4633e.G(j10)), false), i10, i11, 33);
        } else if (x.a(b7, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(v.c(j10)), i10, i11, 33);
        }
    }

    public static final void d(Spannable spannable, b bVar, int i10, int i11) {
        int collectionSizeOrDefault;
        if (bVar != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(bVar, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = bVar.f50308a.iterator();
            while (it.hasNext()) {
                arrayList.add(((C4000a) it.next()).f50306a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i10, i11, 33);
        }
    }
}
