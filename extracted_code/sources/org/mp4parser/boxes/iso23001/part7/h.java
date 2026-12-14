package org.mp4parser.boxes.iso23001.part7;

/* loaded from: classes4.dex */
public final class h extends a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53685a;

    /* renamed from: b, reason: collision with root package name */
    public short f53686b;

    /* renamed from: c, reason: collision with root package name */
    public int f53687c;

    public /* synthetic */ h(int i10) {
        this.f53685a = i10;
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final int clear() {
        switch (this.f53685a) {
            case 0:
                return this.f53687c;
            default:
                return this.f53686b;
        }
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final long encrypted() {
        int i10;
        switch (this.f53685a) {
            case 0:
                i10 = this.f53686b;
                break;
            default:
                i10 = this.f53687c;
                break;
        }
        return i10;
    }
}
