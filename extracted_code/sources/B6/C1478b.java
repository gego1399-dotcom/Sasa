package b6;

import com.braze.enums.DataStoreKey;
import com.braze.storage.DataStoreProvider;
import kotlin.jvm.functions.Function0;

/* renamed from: b6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1478b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22851a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f22852b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22853c;

    public /* synthetic */ C1478b(DataStoreKey dataStoreKey, Object obj, int i10) {
        this.f22851a = i10;
        this.f22852b = dataStoreKey;
        this.f22853c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String readData$lambda$1;
        String writeData$lambda$0;
        switch (this.f22851a) {
            case 0:
                readData$lambda$1 = DataStoreProvider.readData$lambda$1(this.f22852b, this.f22853c);
                return readData$lambda$1;
            default:
                writeData$lambda$0 = DataStoreProvider.writeData$lambda$0(this.f22852b, this.f22853c);
                return writeData$lambda$0;
        }
    }
}
