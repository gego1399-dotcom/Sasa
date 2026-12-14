package Ib;

import android.accounts.Account;
import android.os.Parcel;
import cc.AbstractC1600a;

/* loaded from: classes3.dex */
public final class y extends AbstractC1600a implements InterfaceC0512a {
    @Override // Ib.InterfaceC0512a
    public final Account d() {
        Parcel G02 = G0(2, I0());
        Account account = (Account) cc.j.a(G02, Account.CREATOR);
        G02.recycle();
        return account;
    }
}
