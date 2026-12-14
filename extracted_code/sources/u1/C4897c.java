package u1;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: u1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4897c extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C4897c f55311d;

    /* renamed from: e, reason: collision with root package name */
    public static final C4897c f55312e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4897c f55313f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55314c;

    static {
        int i10 = 0;
        f55311d = new C4897c(i10, 0);
        f55312e = new C4897c(i10, 1);
        f55313f = new C4897c(i10, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4897c(int i10, int i11) {
        super(i10);
        this.f55314c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f55314c) {
        }
        return UUID.randomUUID();
    }
}
