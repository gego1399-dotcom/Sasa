package ui;

import Rj.InterfaceC0848d;
import kotlin.Unit;

/* renamed from: ui.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4962e {

    /* renamed from: a, reason: collision with root package name */
    public static final Mi.a f55896a;

    /* renamed from: b, reason: collision with root package name */
    public static final Am.b f55897b;

    static {
        Rj.y yVar;
        InterfaceC0848d b7 = kotlin.jvm.internal.w.f50902a.b(Unit.class);
        try {
            yVar = kotlin.jvm.internal.w.a(Unit.class);
        } catch (Throwable unused) {
            yVar = null;
        }
        f55896a = new Mi.a("ValidateMark", new Qi.a(b7, yVar));
        f55897b = Am.d.c("io.ktor.client.plugins.DefaultResponseValidation");
    }
}
