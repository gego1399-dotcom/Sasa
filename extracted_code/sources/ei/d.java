package ei;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lei/d;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "image_picker_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class d extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final String f44131a;

    /* renamed from: b, reason: collision with root package name */
    public final String f44132b;

    public d(String str, String str2) {
        this.f44131a = str;
        this.f44132b = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f44132b;
    }
}
