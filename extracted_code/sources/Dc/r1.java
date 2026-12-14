package dc;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r1 extends j1 {

    /* renamed from: b, reason: collision with root package name */
    public final String f42227b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f42228c;

    public r1(String str, ArrayList arrayList) {
        Preconditions.checkNotNull(str, "Instruction name must be a string.");
        Preconditions.checkNotNull(arrayList);
        this.f42227b = str;
        this.f42228c = arrayList;
    }

    @Override // dc.j1
    /* renamed from: toString, reason: merged with bridge method [inline-methods] */
    public final String a() {
        String obj = this.f42228c.toString();
        String str = this.f42227b;
        StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(3, str), obj));
        sb2.append("*");
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        return sb2.toString();
    }
}
