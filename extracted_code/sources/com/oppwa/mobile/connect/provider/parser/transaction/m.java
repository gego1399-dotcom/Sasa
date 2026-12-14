package com.oppwa.mobile.connect.provider.parser.transaction;

import android.os.Parcelable;
import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.model.response.transaction.AmazonPayTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.ThreeDS;
import com.oppwa.mobile.connect.provider.model.response.transaction.TransactionResponse;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class m implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Parcelable f39885b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f39886c;

    public /* synthetic */ m(a aVar, Parcelable parcelable, int i10) {
        this.f39884a = i10;
        this.f39886c = aVar;
        this.f39885b = parcelable;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39884a) {
            case 0:
                this.f39886c.a((Transaction) this.f39885b, (TransactionResponse) obj);
                break;
            case 1:
                ((c) this.f39886c).a((Transaction) this.f39885b, (AmazonPayTransactionResponse.AdditionalAttributes) obj);
                break;
            default:
                ((f) this.f39886c).a((ThreeDS2Info) this.f39885b, (ThreeDS.Config) obj);
                break;
        }
    }
}
