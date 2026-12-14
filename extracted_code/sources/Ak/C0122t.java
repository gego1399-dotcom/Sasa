package Ak;

import java.io.IOException;

/* renamed from: Ak.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0122t extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0105b f944a;

    public C0122t(String str) {
        super(str);
        this.f944a = null;
    }

    public static C0122t a() {
        return new C0122t("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
