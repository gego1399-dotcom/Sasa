package f8;

/* loaded from: classes3.dex */
public final class b implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final b f44609b = new b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final b f44610c = new b(1);

    /* renamed from: d, reason: collision with root package name */
    public static final b f44611d = new b(2);

    /* renamed from: e, reason: collision with root package name */
    public static final b f44612e = new b(3);

    /* renamed from: f, reason: collision with root package name */
    public static final b f44613f = new b(4);

    /* renamed from: g, reason: collision with root package name */
    public static final b f44614g = new b(5);

    /* renamed from: h, reason: collision with root package name */
    public static final b f44615h = new b(6);

    /* renamed from: i, reason: collision with root package name */
    public static final b f44616i = new b(7);

    /* renamed from: j, reason: collision with root package name */
    public static final b f44617j = new b(8);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44618a;

    public /* synthetic */ b(int i10) {
        this.f44618a = i10;
    }

    @Override // f8.c
    public final String getKey() {
        switch (this.f44618a) {
            case 0:
                return "disable_analytics";
            case 1:
                return "enable_capture_rm_saved_card_cvv";
            case 2:
                return "enable_card_scanner";
            case 3:
                return "disable_forwarding_emails";
            case 4:
                return "disable_native_remember_me_authentication";
            case 5:
                return "enable_remember_me_discreet_ui";
            case 6:
                return "enable_custom_tabs";
            case 7:
                return "enable_stored_cards_with_remember_me";
            default:
                return "enable_hide_rm_prefilled_data";
        }
    }
}
