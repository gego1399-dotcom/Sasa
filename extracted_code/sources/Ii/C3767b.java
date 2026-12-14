package ii;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lii/b;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "url_launcher_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: ii.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3767b extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final String f47182a = "NO_ACTIVITY";

    /* renamed from: b, reason: collision with root package name */
    public final String f47183b = "Launching a URL requires a foreground activity.";

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f47183b;
    }
}
