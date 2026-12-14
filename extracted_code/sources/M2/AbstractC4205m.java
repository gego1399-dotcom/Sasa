package m2;

import androidx.fragment.app.I;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lm2/m;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: m2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4205m extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final I f51597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4205m(I fragment, String str) {
        super(str);
        Intrinsics.d(fragment, "fragment");
        this.f51597a = fragment;
    }
}
