package c8;

import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: c8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1598a {

    /* renamed from: a, reason: collision with root package name */
    public final String f23590a;

    /* renamed from: b, reason: collision with root package name */
    public final Environment f23591b;

    /* renamed from: c, reason: collision with root package name */
    public final DesignTokens f23592c;

    static {
        int i10 = DesignTokens.$stable;
    }

    public C1598a(String publicKey, Environment environment, DesignTokens designTokens) {
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(environment, "environment");
        this.f23590a = publicKey;
        this.f23591b = environment;
        this.f23592c = designTokens;
    }
}
