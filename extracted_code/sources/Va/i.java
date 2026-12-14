package Va;

import java.util.Arrays;

/* loaded from: classes.dex */
public enum i {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE_ONLY(true, true, false, false, false, true),
    /* JADX INFO: Fake field, exist only in values array */
    KATANA_ONLY(false, true, false, false, false, false),
    /* JADX INFO: Fake field, exist only in values array */
    WEB_ONLY(false, false, true, false, true, false),
    /* JADX INFO: Fake field, exist only in values array */
    DIALOG_ONLY(false, true, true, false, true, true),
    /* JADX INFO: Fake field, exist only in values array */
    DEVICE_AUTH(false, false, false, true, false, false);


    /* renamed from: a, reason: collision with root package name */
    public final boolean f16952a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16953b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16954c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16955d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16956e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f16957f;

    i(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f16952a = z5;
        this.f16953b = z6;
        this.f16954c = z10;
        this.f16955d = z11;
        this.f16956e = z12;
        this.f16957f = z13;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static i[] valuesCustom() {
        return (i[]) Arrays.copyOf(values(), 6);
    }
}
