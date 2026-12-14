package hd;

import com.google.android.gms.internal.identity.C2111q;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public abstract class O {

    /* renamed from: a, reason: collision with root package name */
    public static final C2111q f46239a;

    /* renamed from: b, reason: collision with root package name */
    public static final C2111q f46240b;

    static {
        try {
            f46239a = new C2111q(K.class.getDeclaredField(Param.MAP));
            try {
                f46240b = new C2111q(K.class.getDeclaredField("size"));
            } catch (NoSuchFieldException e10) {
                throw new AssertionError(e10);
            }
        } catch (NoSuchFieldException e11) {
            throw new AssertionError(e11);
        }
    }
}
