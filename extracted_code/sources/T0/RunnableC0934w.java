package T0;

import kotlin.jvm.functions.Function0;

/* renamed from: T0.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0934w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f15486b;

    public /* synthetic */ RunnableC0934w(int i10, Function0 function0) {
        this.f15485a = i10;
        this.f15486b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15485a;
        Function0 function0 = this.f15486b;
        switch (i10) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                function0.invoke();
                break;
            case 4:
                function0.invoke();
                break;
            case 5:
                function0.invoke();
                break;
            default:
                int i11 = ug.v0.f55782F;
                function0.invoke();
                break;
        }
    }
}
