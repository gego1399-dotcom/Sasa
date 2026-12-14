package j2;

import android.text.Editable;
import h2.u;

/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3903a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f49747a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile C3903a f49748b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f49749c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f49749c;
        return cls != null ? new u(cls, charSequence) : super.newEditable(charSequence);
    }
}
