package f8;

import com.checkout.components.interfaces.insight.Constants;

/* loaded from: classes3.dex */
public final class a implements f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f44601b = new a(0);

    /* renamed from: c, reason: collision with root package name */
    public static final a f44602c = new a(1);

    /* renamed from: d, reason: collision with root package name */
    public static final a f44603d = new a(2);

    /* renamed from: e, reason: collision with root package name */
    public static final a f44604e = new a(3);

    /* renamed from: f, reason: collision with root package name */
    public static final a f44605f = new a(4);

    /* renamed from: g, reason: collision with root package name */
    public static final a f44606g = new a(5);

    /* renamed from: h, reason: collision with root package name */
    public static final a f44607h = new a(6);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44608a;

    public /* synthetic */ a(int i10) {
        this.f44608a = i10;
    }

    @Override // f8.c
    public final String getKey() {
        switch (this.f44608a) {
            case 0:
                return "kill_switch_analytics_observability";
            case 1:
                return "ignore_remember_me_email";
            case 2:
                return "disable_native_remember_me_authentication";
            case 3:
                return "use_remember_me_discreet_ui";
            case 4:
                return Constants.FORCE_LOGS_ENABLED;
            case 5:
                return Constants.LOGS_ENABLED;
            default:
                return "use_stored_cards_with_remember_me";
        }
    }
}
