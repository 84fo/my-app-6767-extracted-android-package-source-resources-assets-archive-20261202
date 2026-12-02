package p295mj;

import androidx.annotation.NonNull;
import com.roblox.client.purchase.model.PurchaseVerificationResponse;
import dj.C3861g;
import p294mi.C8075j;
import p294mi.InterfaceC8071f;
import p294mi.InterfaceC8077l;
import p338oi.InterfaceC9697a;
import p340ok.C9721q;
import p365pj.C10056a;

/* JADX INFO: renamed from: mj.r */
/* JADX INFO: loaded from: classes2.dex */
public class C8103r {

    /* JADX INFO: renamed from: a */
    public InterfaceC8071f f30295a;

    /* JADX INFO: renamed from: b */
    public C3861g f30296b = C3861g.m19667b();

    /* JADX INFO: renamed from: mj.r$a */
    public class a implements InterfaceC8077l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f30297a;

        public a(c cVar) {
            this.f30297a = cVar;
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: a */
        public void mo15442a(C8075j c8075j) {
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            b bVar;
            String strM32884a = c8075j.m32884a();
            C9721q.m38948h("rbx.purchaseflow", "Verify Purchase callback. response code " + c8075j.m32885b() + " responseBody = " + strM32884a + ".");
            int iM32885b = c8075j.m32885b();
            if (iM32885b == 200) {
                C9721q.m38948h("rbx.purchaseflow", "Verification success");
                bVar = b.OK;
                C8103r.this.f30296b.m19683L();
            } else if (iM32885b == 500) {
                C9721q.m38945e("rbx.purchaseflow", "Server error");
                bVar = b.UNKNOWN;
                C8103r.this.f30296b.m19686O();
            } else if (iM32885b == 400) {
                C9721q.m38945e("rbx.purchaseflow", "Service was unable to validate receiptId.");
                bVar = b.ERROR;
                C8103r.this.f30296b.m19684M();
            } else if (iM32885b != 401) {
                C9721q.m38945e("rbx.purchaseflow", "Unknown");
                bVar = b.UNKNOWN;
                C8103r.this.f30296b.m19687P();
            } else {
                C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request.");
                bVar = b.BOGUS;
                C8103r.this.f30296b.m19685N();
            }
            PurchaseVerificationResponse purchaseVerificationResponseM40142a = C10056a.m40142a(strM32884a);
            c cVar = this.f30297a;
            if (cVar != null) {
                cVar.mo32942a(bVar, purchaseVerificationResponseM40142a);
            }
        }
    }

    /* JADX INFO: renamed from: mj.r$b */
    public enum b {
        OK,
        ERROR,
        BOGUS,
        EMPTY_RESPONSE,
        UNKNOWN
    }

    /* JADX INFO: renamed from: mj.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo32942a(b bVar, PurchaseVerificationResponse purchaseVerificationResponse);
    }

    public C8103r(@NonNull InterfaceC8071f interfaceC8071f) {
        this.f30295a = interfaceC8071f;
    }

    /* JADX INFO: renamed from: b */
    public void m32940b(String str, InterfaceC9697a interfaceC9697a, c cVar) {
        this.f30295a.mo32881a(str, interfaceC9697a, null, new a(cVar)).m32859b();
        this.f30296b.m19682K();
    }
}
