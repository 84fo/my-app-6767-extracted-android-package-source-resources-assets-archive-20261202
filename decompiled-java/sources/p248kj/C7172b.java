package p248kj;

import bh.C1250b1;
import ph.C10050c;

/* JADX INFO: renamed from: kj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C7172b extends C7171a {

    /* JADX INFO: renamed from: a */
    public C10050c f28002a;

    public C7172b(C10050c c10050c) {
        this.f28002a = c10050c;
    }

    @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return new String[]{"channel_param", "default_channel_param", "base_url_param", "default_base_url_param", "settings_param", "user_agent_param", "default_user_agent_param", "dev_rpc_ip_port_override", "dev_branch", "dev_commit", "browser_tracker_id"};
    }

    @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
    public String getString(int i10) {
        if (i10 == getColumnIndex("channel_param")) {
            return this.f28002a.m40124h();
        }
        if (i10 == getColumnIndex("default_channel_param")) {
            return this.f28002a.m40119c();
        }
        if (i10 == getColumnIndex("base_url_param")) {
            return this.f28002a.m40117a();
        }
        if (i10 == getColumnIndex("default_base_url_param")) {
            return this.f28002a.m40118b();
        }
        if (i10 == getColumnIndex("settings_param")) {
            return this.f28002a.m40126j();
        }
        if (i10 == getColumnIndex("user_agent_param")) {
            return this.f28002a.m40127k();
        }
        if (i10 == getColumnIndex("default_user_agent_param")) {
            return this.f28002a.m40120d();
        }
        if (i10 == getColumnIndex("dev_rpc_ip_port_override")) {
            return this.f28002a.m40123g();
        }
        if (i10 == getColumnIndex("dev_branch")) {
            return this.f28002a.m40121e();
        }
        if (i10 == getColumnIndex("dev_commit")) {
            return this.f28002a.m40122f();
        }
        if (i10 == getColumnIndex("browser_tracker_id")) {
            return String.valueOf(C1250b1.f5126u);
        }
        return null;
    }
}
