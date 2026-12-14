package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1221c0 extends C1246p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f20495b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1221c0(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.f20495b = appCompatTextView;
    }

    @Override // androidx.appcompat.widget.C1246p, androidx.appcompat.widget.InterfaceC1219b0
    public final void d(int i10) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i10);
    }

    @Override // androidx.appcompat.widget.C1246p, androidx.appcompat.widget.InterfaceC1219b0
    public final void g(int i10) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i10);
    }
}
