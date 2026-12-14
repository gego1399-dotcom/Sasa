package H5;

import com.braze.storage.v1;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6169a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6170b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6171c;

    public /* synthetic */ d(long j10, com.braze.dispatch.f fVar) {
        this.f6170b = j10;
        this.f6171c = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6169a) {
            case 0:
                return com.braze.dispatch.f.b(this.f6170b, (com.braze.dispatch.f) this.f6171c);
            default:
                return v1.a((Map.Entry) this.f6171c, this.f6170b);
        }
    }

    public /* synthetic */ d(Map.Entry entry, long j10) {
        this.f6171c = entry;
        this.f6170b = j10;
    }
}
