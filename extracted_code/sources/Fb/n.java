package Fb;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes3.dex */
public final class n extends BasePendingResult {

    /* renamed from: o, reason: collision with root package name */
    public final k f5108o;

    public n(k kVar, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.f5108o = kVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final k createFailedResult(Status status) {
        return this.f5108o;
    }
}
