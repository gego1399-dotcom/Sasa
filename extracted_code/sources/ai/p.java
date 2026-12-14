package ai;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lai/p;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "jc/g", "firebase_database_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class p extends Exception {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19980c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f19981a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f19982b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String code, String errorMessage, LinkedHashMap linkedHashMap) {
        super(errorMessage);
        Intrinsics.d(code, "code");
        Intrinsics.d(errorMessage, "errorMessage");
        this.f19981a = code;
        LinkedHashMap A9 = y.A(linkedHashMap);
        A9.put("code", code);
        A9.put("message", errorMessage);
        this.f19982b = A9;
    }

    /* renamed from: a, reason: from getter */
    public final LinkedHashMap getF19982b() {
        return this.f19982b;
    }
}
