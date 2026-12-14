package P;

import android.R;
import android.os.Build;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f11822d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g0[] f11823e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f11824a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11825b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11826c;

    static {
        g0 g0Var = new g0("Cut", 0, S.e.f14623a, R.string.cut, R.attr.actionModeCutDrawable);
        g0 g0Var2 = new g0("Copy", 1, S.e.f14624b, R.string.copy, R.attr.actionModeCopyDrawable);
        g0 g0Var3 = new g0("Paste", 2, S.e.f14625c, R.string.paste, R.attr.actionModePasteDrawable);
        g0 g0Var4 = new g0("SelectAll", 3, S.e.f14626d, R.string.selectAll, R.attr.actionModeSelectAllDrawable);
        g0 g0Var5 = new g0("Autofill", 4, S.e.f14627e, Build.VERSION.SDK_INT <= 26 ? com.talabat.R.string.autofill : R.string.autofill, 0);
        f11822d = g0Var5;
        g0[] g0VarArr = {g0Var, g0Var2, g0Var3, g0Var4, g0Var5};
        f11823e = g0VarArr;
        P4.y.P(g0VarArr);
    }

    public g0(String str, int i10, Object obj, int i11, int i12) {
        this.f11824a = obj;
        this.f11825b = i11;
        this.f11826c = i12;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) f11823e.clone();
    }
}
