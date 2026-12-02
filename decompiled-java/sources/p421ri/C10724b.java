package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import java.util.ArrayList;
import mw.C8426c;
import org.json.JSONArray;
import org.json.JSONObject;
import p340ok.C9721q;
import p593yh.C13267f;

/* JADX INFO: renamed from: ri.b */
/* JADX INFO: loaded from: classes2.dex */
public class C10724b extends C0202b {

    /* JADX INFO: renamed from: ri.b$a */
    public class a implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            String strOptString = abstractC0201a.m665f().optString("placeID");
            if (strOptString == null) {
                abstractC0201a.mo660a(false, null);
                return;
            }
            C9721q.m38949i("rbx.hybrid", "ShareGameToChat.execute() " + strOptString);
            abstractC0201a.mo660a(true, null);
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: ri.b$b */
    public class b implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            JSONObject jSONObjectOptJSONObject;
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectM665f = abstractC0201a.m665f();
            if (jSONObjectM665f != null && (jSONObjectOptJSONObject = jSONObjectM665f.optJSONObject("params")) != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("userIds");
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    long jOptLong = jSONArrayOptJSONArray.optLong(i10, -1L);
                    if (jOptLong != -1) {
                        arrayList.add(Long.valueOf(jOptLong));
                    }
                }
            }
            if (arrayList.size() <= 0) {
                abstractC0201a.mo660a(false, null);
            } else {
                C8426c.m34652d().m34659j(new C13267f(-1L, ((Long) arrayList.get(0)).longValue()));
                abstractC0201a.mo660a(true, null);
            }
        }

        public b() {
        }
    }

    public C10724b() {
        super("Chat");
        m673d("startChatConversation", new b());
        m673d("shareGameToChat", new a());
    }
}
