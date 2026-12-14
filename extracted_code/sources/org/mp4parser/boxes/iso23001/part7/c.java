package org.mp4parser.boxes.iso23001.part7;

/* loaded from: classes4.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53673a;

    /* renamed from: b, reason: collision with root package name */
    public int f53674b;

    /* renamed from: c, reason: collision with root package name */
    public byte f53675c;

    public /* synthetic */ c(int i10) {
        this.f53673a = i10;
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final int clear() {
        switch (this.f53673a) {
            case 0:
                return this.f53675c;
            default:
                return this.f53674b;
        }
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final long encrypted() {
        int i10;
        switch (this.f53673a) {
            case 0:
                i10 = this.f53674b;
                break;
            default:
                i10 = this.f53675c;
                break;
        }
        return i10;
    }
}
