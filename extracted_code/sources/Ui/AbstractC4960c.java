package ui;

import Rj.InterfaceC0848d;
import qi.InterfaceC4666a;
import ug.n0;
import v6.C5027a;
import vi.C5066c;

/* renamed from: ui.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4960c {

    /* renamed from: a, reason: collision with root package name */
    public static final Mi.a f55892a;

    /* renamed from: b, reason: collision with root package name */
    public static final Mi.a f55893b;

    /* renamed from: c, reason: collision with root package name */
    public static final C5066c f55894c;

    static {
        Rj.y yVar;
        InterfaceC0848d b7 = kotlin.jvm.internal.w.f50902a.b(InterfaceC4666a.class);
        Rj.y yVar2 = null;
        try {
            yVar = kotlin.jvm.internal.w.a(InterfaceC4666a.class);
        } catch (Throwable unused) {
            yVar = null;
        }
        f55892a = new Mi.a("UploadProgressListenerAttributeKey", new Qi.a(b7, yVar));
        InterfaceC0848d b8 = kotlin.jvm.internal.w.f50902a.b(InterfaceC4666a.class);
        try {
            yVar2 = kotlin.jvm.internal.w.a(InterfaceC4666a.class);
        } catch (Throwable unused2) {
        }
        f55893b = new Mi.a("DownloadProgressListenerAttributeKey", new Qi.a(b8, yVar2));
        f55894c = q1.z.b("BodyProgress", new C5027a(9), new n0(8));
    }
}
