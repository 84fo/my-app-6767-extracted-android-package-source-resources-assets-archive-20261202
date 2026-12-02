package p274lj;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import bh.C1250b1;
import com.appsflyer.sdk_base.referrer.Payload;
import p248kj.C7171a;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.j */
/* JADX INFO: loaded from: classes2.dex */
public class C7595j extends AbstractC7586a {

    /* JADX INFO: renamed from: a */
    public Context f29015a;

    /* JADX INFO: renamed from: lj.j$a */
    public class a extends C7171a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f29016a;

        public a(String str) {
            this.f29016a = str;
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[]{"user_agent_param"};
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            return this.f29016a;
        }
    }

    public C7595j(Context context) {
        this.f29015a = context;
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        String queryParameter = uri.getQueryParameter("user_agent_param");
        C1250b1.m6756S0(this.f29015a);
        if (queryParameter == null) {
            queryParameter = Payload.SOURCE_GOOGLE;
        }
        return new a(C1250b1.m6802n(this.f29015a, queryParameter));
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetUserAgent;
        }
        return null;
    }
}
