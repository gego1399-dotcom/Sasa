package K8;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final e f9104b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f9105c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f9106d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f9107e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f9108f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f9109g;

    /* renamed from: a, reason: collision with root package name */
    public final String f9110a;

    static {
        e eVar = new e("InitialisationSucceeded", 0, "initialisation_succeeded");
        f9104b = eVar;
        e eVar2 = new e("PaymentActionInitialised", 1, "payment_action_initialised");
        f9105c = eVar2;
        e eVar3 = new e("PaymentActionCompleted", 2, "payment_action_completed");
        f9106d = eVar3;
        e eVar4 = new e("Press", 3, "press");
        f9107e = eVar4;
        e eVar5 = new e("PaymentMethodSelected", 4, "payment_method_selected");
        f9108f = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        f9109g = eVarArr;
        y.P(eVarArr);
    }

    public e(String str, int i10, String str2) {
        this.f9110a = str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f9109g.clone();
    }
}
