package Ha;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6316a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6317b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6318c;

    public l(String str, boolean z5) {
        this.f6318c = str;
        this.f6317b = z5;
    }

    public String toString() {
        switch (this.f6316a) {
            case 0:
                String str = this.f6317b ? "Applink" : "Unclassified";
                String str2 = this.f6318c;
                if (str2 == null) {
                    return str;
                }
                return str + '(' + ((Object) str2) + ')';
            default:
                return super.toString();
        }
    }

    public l(boolean z5, String str) {
        this.f6317b = z5;
        this.f6318c = str;
    }
}
