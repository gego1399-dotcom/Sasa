package e1;

import android.text.Layout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e1.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3166o {

    /* renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f43884a;

    /* renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f43885b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (Intrinsics.areEqual(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (Intrinsics.areEqual(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f43884a = alignment;
        f43885b = alignment2;
    }
}
