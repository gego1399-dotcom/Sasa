package S;

import android.view.textclassifier.TextClassification;

/* loaded from: classes3.dex */
public final class h extends b {

    /* renamed from: b, reason: collision with root package name */
    public final TextClassification f14629b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14630c;

    public h(Object obj, TextClassification textClassification, int i10) {
        super(obj);
        this.f14629b = textClassification;
        this.f14630c = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb2.append(this.f14617a);
        sb2.append(", textClassification=");
        sb2.append(this.f14629b);
        sb2.append(", index=");
        return j0.f.j(sb2, this.f14630c, ')');
    }
}
