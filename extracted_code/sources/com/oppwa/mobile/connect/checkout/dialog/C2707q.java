package com.oppwa.mobile.connect.checkout.dialog;

import android.text.TextUtils;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;
import com.oppwa.mobile.connect.checkout.meta.CheckoutValidationResult;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.ikanooi.IkanoOiPaymentParams;
import com.oppwa.mobile.connect.utils.StringUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2707q {

    /* renamed from: a, reason: collision with root package name */
    private static Pattern f39215a;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$e */
    public class e implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return 0;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yyyy", Locale.US);
            simpleDateFormat.setLenient(false);
            try {
                simpleDateFormat.parse(charSequence.toString());
                return -1;
            } catch (ParseException unused) {
                return R.string.checkout_error_date_of_birth;
            }
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$n */
    public static class n {

        /* renamed from: a, reason: collision with root package name */
        private final Pattern f39226a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f39227b;

        /* renamed from: c, reason: collision with root package name */
        private final int f39228c;

        public n(Pattern pattern, boolean z5, int i10) {
            this.f39226a = pattern;
            this.f39227b = z5;
            this.f39228c = i10;
        }

        public int a() {
            return this.f39228c;
        }

        public Pattern b() {
            return this.f39226a;
        }

        public boolean c() {
            return this.f39227b;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$o */
    public static class o {

        /* renamed from: a, reason: collision with root package name */
        private final int f39229a;

        /* renamed from: b, reason: collision with root package name */
        private final int f39230b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f39231c;

        public o(int i10, int i11) {
            this.f39229a = i10;
            this.f39230b = i11;
        }

        public void a(boolean z5) {
            this.f39231c = z5;
        }

        public int b() {
            return this.f39229a;
        }

        public boolean c() {
            return this.f39231c;
        }

        public int a() {
            return this.f39230b;
        }
    }

    public static InputLayout.c b(int i10) {
        return new i(i10);
    }

    public static InputLayout.c c() {
        return new b();
    }

    public static InputLayout.c d() {
        return new e();
    }

    public static InputLayout.c e() {
        return new f();
    }

    public static InputLayout.c f() {
        return a(R.string.checkout_helper_country_code);
    }

    public static InputLayout.c g() {
        return new k();
    }

    public static InputLayout.c h() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Pattern i() {
        if (f39215a == null) {
            f39215a = Pattern.compile("[0-9]{2}/[0-9]{2,4}");
        }
        return f39215a;
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$d */
    public class d implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39218a;

        public d(int i10) {
            this.f39218a = i10;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            if (TextUtils.isEmpty(charSequence)) {
                return a();
            }
            return -1;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return this.f39218a;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$f */
    public class f implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            if (CardPaymentParams.isHolderValid(charSequence.toString())) {
                return -1;
            }
            return R.string.checkout_error_card_holder_invalid;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            if (iPaymentFormListener != null) {
                return iPaymentFormListener.onCardHolderValidate(str);
            }
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_card_holder_invalid;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$l */
    public class l implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39225a;

        public l(String str) {
            this.f39225a = str;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            if (IkanoOiPaymentParams.isNationalIdentifierValid(charSequence.toString(), this.f39225a)) {
                return -1;
            }
            return a();
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_national_identifier_invalid;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$m */
    public class m implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            if (BankAccountPaymentParams.isHolderValid(charSequence.toString())) {
                return -1;
            }
            return a();
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_account_holder_invalid;
        }
    }

    public static InputLayout.c a(C2711v c2711v, n nVar) {
        return new g(c2711v, nVar);
    }

    public static InputLayout.c b() {
        return new m();
    }

    public static InputLayout.c c(int i10) {
        return new d(i10);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$i */
    public class i implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39223a;

        public i(int i10) {
            this.f39223a = i10;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            int length = charSequence.length();
            int i10 = this.f39223a;
            if (length != i10) {
                return i10 == 4 ? R.string.checkout_error_security_code_invalid_amex : R.string.checkout_error_security_code_invalid;
            }
            return -1;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_security_code_invalid;
        }
    }

    public static InputLayout.c a(C2701k c2701k, o oVar) {
        return new h(oVar, c2701k);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$k */
    public class k implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.replaceNonstandardDigits(sb2);
            if (CardPaymentParams.isMobilePhoneNumberValid(sb2.toString())) {
                return -1;
            }
            return R.string.checkout_error_mobile_phone_number_invalid;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_mobile_phone_number_invalid;
        }
    }

    public static InputLayout.c a(int i10) {
        return new j(i10);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$j */
    public class j implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39224a;

        public j(int i10) {
            this.f39224a = i10;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.removeSubstring(sb2, "+");
            int i10 = !CardPaymentParams.isCountryCodeValid(sb2.toString()) ? this.f39224a : -1;
            StringUtils.wipeString(sb2);
            return i10;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return this.f39224a;
        }
    }

    public static InputLayout.c a(String str) {
        return new l(str);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$c */
    public class c implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.replaceNonstandardDigits(sb2);
            if (!BankAccountPaymentParams.isRoutingNumberValid(sb2.toString())) {
                return a();
            }
            StringUtils.wipeString(sb2);
            return -1;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_routing_number_invalid;
        }
    }

    public static InputLayout.c a(C2711v c2711v, boolean z5) {
        return new a(c2711v, z5);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$b */
    public class b implements InputLayout.c {
        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.replaceNonstandardDigits(sb2);
            String sb3 = sb2.toString();
            if (!BankAccountPaymentParams.isBicValid(sb3) && !BankAccountPaymentParams.isBankCodeValid(sb3)) {
                return a();
            }
            StringUtils.wipeString(sb2);
            return -1;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return R.string.checkout_error_bic_bank_code_invalid;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$g */
    public class g implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2711v f39219a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f39220b;

        public g(C2711v c2711v, n nVar) {
            this.f39219a = c2711v;
            this.f39220b = nVar;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.removeSubstring(sb2, this.f39219a.a());
            StringUtils.replaceNonstandardDigits(sb2);
            int a2 = !a(sb2.toString()) ? this.f39220b.a() : -1;
            StringUtils.wipeString(sb2);
            return a2;
        }

        private boolean a(String str) {
            if (CardPaymentParams.isNumberValid(str, this.f39220b.c())) {
                return this.f39220b.b() == null || this.f39220b.b().matcher(str).find();
            }
            return false;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return this.f39220b.a();
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$h */
    public class h implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f39221a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2701k f39222b;

        public h(o oVar, C2701k c2701k) {
            this.f39221a = oVar;
            this.f39222b = c2701k;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            String replaceNonstandardDigits = StringUtils.replaceNonstandardDigits(charSequence.toString());
            if (replaceNonstandardDigits == null || !C2707q.i().matcher(replaceNonstandardDigits).matches()) {
                return this.f39221a.b();
            }
            String replaceNonstandardDigits2 = StringUtils.replaceNonstandardDigits(this.f39222b.a());
            String replaceNonstandardDigits3 = StringUtils.replaceNonstandardDigits(this.f39222b.b());
            if (!CardPaymentParams.isExpiryMonthValid(replaceNonstandardDigits2) || !CardPaymentParams.isExpiryYearValid(replaceNonstandardDigits3)) {
                return this.f39221a.b();
            }
            if (this.f39221a.c() || !CardPaymentParams.isCardExpired(replaceNonstandardDigits2, replaceNonstandardDigits3)) {
                return -1;
            }
            return this.f39221a.a();
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            return this.f39221a.b();
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.q$a */
    public class a implements InputLayout.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2711v f39216a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f39217b;

        public a(C2711v c2711v, boolean z5) {
            this.f39216a = c2711v;
            this.f39217b = z5;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence);
            StringUtils.removeSubstring(sb2, this.f39216a.a());
            StringUtils.replaceNonstandardDigits(sb2);
            String sb3 = sb2.toString();
            int i10 = (!this.f39217b || BankAccountPaymentParams.isIbanValid(sb3) || BankAccountPaymentParams.isAccountNumberValid(sb3)) ? (this.f39217b || BankAccountPaymentParams.isIbanValid(sb3)) ? -1 : R.string.checkout_error_iban_invalid : R.string.checkout_error_iban_account_number_invalid;
            StringUtils.wipeString(sb2);
            return i10;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener) {
            return CheckoutValidationResult.DEFAULT;
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.c
        public int a() {
            if (this.f39217b) {
                return R.string.checkout_error_iban_account_number_invalid;
            }
            return R.string.checkout_error_iban_invalid;
        }
    }
}
