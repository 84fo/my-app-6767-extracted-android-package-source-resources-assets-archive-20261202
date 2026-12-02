package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import bh.C1312u0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import dj.C3861g;
import org.json.JSONObject;
import p340ok.C9724t;

/* JADX INFO: renamed from: ri.o */
/* JADX INFO: loaded from: classes2.dex */
public class C10737o extends C0202b {

    /* JADX INFO: renamed from: ri.o$a */
    public class a implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            JSONObject jSONObjectM665f = abstractC0201a.m665f();
            String strOptString = jSONObjectM665f.optString(Text.type);
            String strOptString2 = jSONObjectM665f.optString("link");
            C3861g.m19667b().m19717q("Android-AppMain-GameShare-ChooserShown");
            if (TextUtils.isEmpty(strOptString2) || strOptString == null) {
                m42215b(abstractC0201a.mo662c(), C1303r0.f5401K0);
                abstractC0201a.mo660a(false, null);
                return;
            }
            String string = Html.fromHtml(strOptString, 63).toString();
            String string2 = Html.fromHtml(strOptString2, 63).toString();
            String string3 = abstractC0201a.mo662c().getString(C1303r0.f5371A0, string);
            C1312u0.m6911x(BuildConfig.FLAVOR, string2);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", string3 + " " + string2);
            intent.putExtra("android.intent.extra.SUBJECT", string3);
            if (!C9724t.m38970a(abstractC0201a.mo662c(), intent)) {
                m42215b(abstractC0201a.mo662c(), C1303r0.f5398J0);
                abstractC0201a.mo660a(false, null);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.PICK_ACTIVITY");
            intent2.putExtra("android.intent.extra.INTENT", intent);
            ((Activity) abstractC0201a.mo662c()).startActivityForResult(intent2, 20103);
            abstractC0201a.mo660a(true, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m42215b(Context context, int i10) {
            DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(context);
            aVar.m791h(context.getString(i10));
            aVar.m793j(C1303r0.f5497u, null);
            aVar.m784a().show();
        }

        public a() {
        }
    }

    public C10737o() {
        super("Social");
        m673d("presentShareDialog", new a());
    }
}
