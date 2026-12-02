package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C0288b;
import androidx.core.view.C0400o0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p183i.C6366a;
import p183i.C6371f;
import p183i.C6375j;
import p204j.DialogC6700l;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {

    /* JADX INFO: renamed from: A */
    public NestedScrollView f721A;

    /* JADX INFO: renamed from: C */
    public Drawable f723C;

    /* JADX INFO: renamed from: D */
    public ImageView f724D;

    /* JADX INFO: renamed from: E */
    public TextView f725E;

    /* JADX INFO: renamed from: F */
    public TextView f726F;

    /* JADX INFO: renamed from: G */
    public View f727G;

    /* JADX INFO: renamed from: H */
    public ListAdapter f728H;

    /* JADX INFO: renamed from: J */
    public int f730J;

    /* JADX INFO: renamed from: K */
    public int f731K;

    /* JADX INFO: renamed from: L */
    public int f732L;

    /* JADX INFO: renamed from: M */
    public int f733M;

    /* JADX INFO: renamed from: N */
    public int f734N;

    /* JADX INFO: renamed from: O */
    public int f735O;

    /* JADX INFO: renamed from: P */
    public boolean f736P;

    /* JADX INFO: renamed from: R */
    public Handler f738R;

    /* JADX INFO: renamed from: a */
    public final Context f740a;

    /* JADX INFO: renamed from: b */
    public final DialogC6700l f741b;

    /* JADX INFO: renamed from: c */
    public final Window f742c;

    /* JADX INFO: renamed from: d */
    public final int f743d;

    /* JADX INFO: renamed from: e */
    public CharSequence f744e;

    /* JADX INFO: renamed from: f */
    public CharSequence f745f;

    /* JADX INFO: renamed from: g */
    public ListView f746g;

    /* JADX INFO: renamed from: h */
    public View f747h;

    /* JADX INFO: renamed from: i */
    public int f748i;

    /* JADX INFO: renamed from: j */
    public int f749j;

    /* JADX INFO: renamed from: k */
    public int f750k;

    /* JADX INFO: renamed from: l */
    public int f751l;

    /* JADX INFO: renamed from: m */
    public int f752m;

    /* JADX INFO: renamed from: o */
    public Button f754o;

    /* JADX INFO: renamed from: p */
    public CharSequence f755p;

    /* JADX INFO: renamed from: q */
    public Message f756q;

    /* JADX INFO: renamed from: r */
    public Drawable f757r;

    /* JADX INFO: renamed from: s */
    public Button f758s;

    /* JADX INFO: renamed from: t */
    public CharSequence f759t;

    /* JADX INFO: renamed from: u */
    public Message f760u;

    /* JADX INFO: renamed from: v */
    public Drawable f761v;

    /* JADX INFO: renamed from: w */
    public Button f762w;

    /* JADX INFO: renamed from: x */
    public CharSequence f763x;

    /* JADX INFO: renamed from: y */
    public Message f764y;

    /* JADX INFO: renamed from: z */
    public Drawable f765z;

    /* JADX INFO: renamed from: n */
    public boolean f753n = false;

    /* JADX INFO: renamed from: B */
    public int f722B = 0;

    /* JADX INFO: renamed from: I */
    public int f729I = -1;

    /* JADX INFO: renamed from: Q */
    public int f737Q = 0;

    /* JADX INFO: renamed from: S */
    public final View.OnClickListener f739S = new ViewOnClickListenerC0216a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a */
        public final int f766a;

        /* JADX INFO: renamed from: b */
        public final int f767b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24588e2);
            this.f767b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6375j.f24593f2, -1);
            this.f766a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6375j.f24598g2, -1);
        }

        /* JADX INFO: renamed from: a */
        public void m774a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f766a, getPaddingRight(), z11 ? getPaddingBottom() : this.f767b);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$a */
    public class ViewOnClickListenerC0216a implements View.OnClickListener {
        public ViewOnClickListenerC0216a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f754o && (message3 = alertController.f756q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f758s || (message2 = alertController.f760u) == null) {
                messageObtain = (view != alertController.f762w || (message = alertController.f764y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f738R.obtainMessage(1, alertController2.f741b).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b */
    public static class C0217b {

        /* JADX INFO: renamed from: A */
        public int f769A;

        /* JADX INFO: renamed from: B */
        public int f770B;

        /* JADX INFO: renamed from: C */
        public int f771C;

        /* JADX INFO: renamed from: D */
        public int f772D;

        /* JADX INFO: renamed from: F */
        public boolean[] f774F;

        /* JADX INFO: renamed from: G */
        public boolean f775G;

        /* JADX INFO: renamed from: H */
        public boolean f776H;

        /* JADX INFO: renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f778J;

        /* JADX INFO: renamed from: K */
        public Cursor f779K;

        /* JADX INFO: renamed from: L */
        public String f780L;

        /* JADX INFO: renamed from: M */
        public String f781M;

        /* JADX INFO: renamed from: N */
        public AdapterView.OnItemSelectedListener f782N;

        /* JADX INFO: renamed from: a */
        public final Context f784a;

        /* JADX INFO: renamed from: b */
        public final LayoutInflater f785b;

        /* JADX INFO: renamed from: d */
        public Drawable f787d;

        /* JADX INFO: renamed from: f */
        public CharSequence f789f;

        /* JADX INFO: renamed from: g */
        public View f790g;

        /* JADX INFO: renamed from: h */
        public CharSequence f791h;

        /* JADX INFO: renamed from: i */
        public CharSequence f792i;

        /* JADX INFO: renamed from: j */
        public Drawable f793j;

        /* JADX INFO: renamed from: k */
        public DialogInterface.OnClickListener f794k;

        /* JADX INFO: renamed from: l */
        public CharSequence f795l;

        /* JADX INFO: renamed from: m */
        public Drawable f796m;

        /* JADX INFO: renamed from: n */
        public DialogInterface.OnClickListener f797n;

        /* JADX INFO: renamed from: o */
        public CharSequence f798o;

        /* JADX INFO: renamed from: p */
        public Drawable f799p;

        /* JADX INFO: renamed from: q */
        public DialogInterface.OnClickListener f800q;

        /* JADX INFO: renamed from: s */
        public DialogInterface.OnCancelListener f802s;

        /* JADX INFO: renamed from: t */
        public DialogInterface.OnDismissListener f803t;

        /* JADX INFO: renamed from: u */
        public DialogInterface.OnKeyListener f804u;

        /* JADX INFO: renamed from: v */
        public CharSequence[] f805v;

        /* JADX INFO: renamed from: w */
        public ListAdapter f806w;

        /* JADX INFO: renamed from: x */
        public DialogInterface.OnClickListener f807x;

        /* JADX INFO: renamed from: y */
        public int f808y;

        /* JADX INFO: renamed from: z */
        public View f809z;

        /* JADX INFO: renamed from: c */
        public int f786c = 0;

        /* JADX INFO: renamed from: e */
        public int f788e = 0;

        /* JADX INFO: renamed from: E */
        public boolean f773E = false;

        /* JADX INFO: renamed from: I */
        public int f777I = -1;

        /* JADX INFO: renamed from: O */
        public boolean f783O = true;

        /* JADX INFO: renamed from: r */
        public boolean f801r = true;

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$a */
        public class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecycleListView f810a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f810a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = C0217b.this.f774F;
                if (zArr != null && zArr[i10]) {
                    this.f810a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b */
        public class b extends CursorAdapter {

            /* JADX INFO: renamed from: a */
            public final int f812a;

            /* JADX INFO: renamed from: b */
            public final int f813b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ RecycleListView f814c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AlertController f815d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f814c = recycleListView;
                this.f815d = alertController;
                Cursor cursor2 = getCursor();
                this.f812a = cursor2.getColumnIndexOrThrow(C0217b.this.f780L);
                this.f813b = cursor2.getColumnIndexOrThrow(C0217b.this.f781M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f812a));
                this.f814c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f813b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0217b.this.f785b.inflate(this.f815d.f733M, viewGroup, false);
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$c */
        public class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AlertController f817a;

            public c(AlertController alertController) {
                this.f817a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                C0217b.this.f807x.onClick(this.f817a.f741b, i10);
                if (C0217b.this.f776H) {
                    return;
                }
                this.f817a.f741b.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$d */
        public class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecycleListView f819a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AlertController f820b;

            public d(RecycleListView recycleListView, AlertController alertController) {
                this.f819a = recycleListView;
                this.f820b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = C0217b.this.f774F;
                if (zArr != null) {
                    zArr[i10] = this.f819a.isItemChecked(i10);
                }
                C0217b.this.f778J.onClick(this.f820b.f741b, i10, this.f819a.isItemChecked(i10));
            }
        }

        public C0217b(Context context) {
            this.f784a = context;
            this.f785b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX INFO: renamed from: a */
        public void m775a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f790g;
            if (view != null) {
                alertController.m760l(view);
            } else {
                CharSequence charSequence = this.f789f;
                if (charSequence != null) {
                    alertController.m765q(charSequence);
                }
                Drawable drawable = this.f787d;
                if (drawable != null) {
                    alertController.m762n(drawable);
                }
                int i10 = this.f786c;
                if (i10 != 0) {
                    alertController.m761m(i10);
                }
                int i11 = this.f788e;
                if (i11 != 0) {
                    alertController.m761m(alertController.m752d(i11));
                }
            }
            CharSequence charSequence2 = this.f791h;
            if (charSequence2 != null) {
                alertController.m763o(charSequence2);
            }
            CharSequence charSequence3 = this.f792i;
            if (charSequence3 == null && this.f793j == null) {
                alertController2 = alertController;
            } else {
                alertController.m759k(-1, charSequence3, this.f794k, null, this.f793j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f795l;
            if (charSequence4 != null || this.f796m != null) {
                alertController2.m759k(-2, charSequence4, this.f797n, null, this.f796m);
            }
            CharSequence charSequence5 = this.f798o;
            if (charSequence5 != null || this.f799p != null) {
                alertController2.m759k(-3, charSequence5, this.f800q, null, this.f799p);
            }
            if (this.f805v != null || this.f779K != null || this.f806w != null) {
                m776b(alertController2);
            }
            View view2 = this.f809z;
            if (view2 != null) {
                if (this.f773E) {
                    alertController2.m768t(view2, this.f769A, this.f770B, this.f771C, this.f772D);
                    return;
                } else {
                    alertController2.m767s(view2);
                    return;
                }
            }
            int i12 = this.f808y;
            if (i12 != 0) {
                alertController2.m766r(i12);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m776b(AlertController alertController) {
            C0217b c0217b;
            AlertController alertController2;
            ListAdapter c0219d;
            RecycleListView recycleListView = (RecycleListView) this.f785b.inflate(alertController.f732L, (ViewGroup) null);
            if (!this.f775G) {
                c0217b = this;
                alertController2 = alertController;
                int i10 = c0217b.f776H ? alertController2.f734N : alertController2.f735O;
                if (c0217b.f779K != null) {
                    c0219d = new SimpleCursorAdapter(c0217b.f784a, i10, c0217b.f779K, new String[]{c0217b.f780L}, new int[]{R.id.text1});
                } else {
                    c0219d = c0217b.f806w;
                    if (c0219d == null) {
                        c0219d = new C0219d(c0217b.f784a, i10, R.id.text1, c0217b.f805v);
                    }
                }
            } else if (this.f779K == null) {
                c0217b = this;
                c0219d = c0217b.new a(this.f784a, alertController.f733M, R.id.text1, this.f805v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                c0217b = this;
                alertController2 = alertController;
                c0219d = c0217b.new b(c0217b.f784a, c0217b.f779K, false, recycleListView, alertController2);
            }
            alertController2.f728H = c0219d;
            alertController2.f729I = c0217b.f777I;
            if (c0217b.f807x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (c0217b.f778J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = c0217b.f782N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (c0217b.f776H) {
                recycleListView.setChoiceMode(1);
            } else if (c0217b.f775G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f746g = recycleListView;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$c */
    public static final class HandlerC0218c extends Handler {

        /* JADX INFO: renamed from: a */
        public WeakReference<DialogInterface> f822a;

        public HandlerC0218c(DialogInterface dialogInterface) {
            this.f822a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f822a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$d */
    public static class C0219d extends ArrayAdapter<CharSequence> {
        public C0219d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC6700l dialogC6700l, Window window) {
        this.f740a = context;
        this.f741b = dialogC6700l;
        this.f742c = window;
        this.f738R = new HandlerC0218c(dialogC6700l);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C6375j.f24476H, C6366a.f24275o, 0);
        this.f730J = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24481I, 0);
        this.f731K = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24491K, 0);
        this.f732L = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24501M, 0);
        this.f733M = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24506N, 0);
        this.f734N = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24516P, 0);
        this.f735O = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24496L, 0);
        this.f736P = typedArrayObtainStyledAttributes.getBoolean(C6375j.f24511O, true);
        this.f743d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6375j.f24486J, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC6700l.m28458o(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m748a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m748a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m749z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C6366a.f24274n, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m750b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public Button m751c(int i10) {
        if (i10 == -3) {
            return this.f762w;
        }
        if (i10 == -2) {
            return this.f758s;
        }
        if (i10 != -1) {
            return null;
        }
        return this.f754o;
    }

    /* JADX INFO: renamed from: d */
    public int m752d(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f740a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: e */
    public ListView m753e() {
        return this.f746g;
    }

    /* JADX INFO: renamed from: f */
    public void m754f() {
        this.f741b.setContentView(m758j());
        m773y();
    }

    /* JADX INFO: renamed from: g */
    public boolean m755g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f721A;
        return nestedScrollView != null && nestedScrollView.m2520t(keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public boolean m756h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f721A;
        return nestedScrollView != null && nestedScrollView.m2520t(keyEvent);
    }

    /* JADX INFO: renamed from: i */
    public final ViewGroup m757i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: j */
    public final int m758j() {
        int i10 = this.f731K;
        return (i10 != 0 && this.f737Q == 1) ? i10 : this.f730J;
    }

    /* JADX INFO: renamed from: k */
    public void m759k(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f738R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f763x = charSequence;
            this.f764y = message;
            this.f765z = drawable;
        } else if (i10 == -2) {
            this.f759t = charSequence;
            this.f760u = message;
            this.f761v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f755p = charSequence;
            this.f756q = message;
            this.f757r = drawable;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m760l(View view) {
        this.f727G = view;
    }

    /* JADX INFO: renamed from: m */
    public void m761m(int i10) {
        this.f723C = null;
        this.f722B = i10;
        ImageView imageView = this.f724D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f724D.setImageResource(this.f722B);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m762n(Drawable drawable) {
        this.f723C = drawable;
        this.f722B = 0;
        ImageView imageView = this.f724D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f724D.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m763o(CharSequence charSequence) {
        this.f745f = charSequence;
        TextView textView = this.f726F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m764p(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f742c.findViewById(C6371f.f24352A);
        View viewFindViewById2 = this.f742c.findViewById(C6371f.f24398z);
        C0400o0.m2228D0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m765q(CharSequence charSequence) {
        this.f744e = charSequence;
        TextView textView = this.f725E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m766r(int i10) {
        this.f747h = null;
        this.f748i = i10;
        this.f753n = false;
    }

    /* JADX INFO: renamed from: s */
    public void m767s(View view) {
        this.f747h = view;
        this.f748i = 0;
        this.f753n = false;
    }

    /* JADX INFO: renamed from: t */
    public void m768t(View view, int i10, int i11, int i12, int i13) {
        this.f747h = view;
        this.f748i = 0;
        this.f753n = true;
        this.f749j = i10;
        this.f750k = i11;
        this.f751l = i12;
        this.f752m = i13;
    }

    /* JADX INFO: renamed from: u */
    public final void m769u(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f754o = button;
        button.setOnClickListener(this.f739S);
        if (TextUtils.isEmpty(this.f755p) && this.f757r == null) {
            this.f754o.setVisibility(8);
            i10 = 0;
        } else {
            this.f754o.setText(this.f755p);
            Drawable drawable = this.f757r;
            if (drawable != null) {
                int i11 = this.f743d;
                drawable.setBounds(0, 0, i11, i11);
                this.f754o.setCompoundDrawables(this.f757r, null, null, null);
            }
            this.f754o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f758s = button2;
        button2.setOnClickListener(this.f739S);
        if (TextUtils.isEmpty(this.f759t) && this.f761v == null) {
            this.f758s.setVisibility(8);
        } else {
            this.f758s.setText(this.f759t);
            Drawable drawable2 = this.f761v;
            if (drawable2 != null) {
                int i12 = this.f743d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f758s.setCompoundDrawables(this.f761v, null, null, null);
            }
            this.f758s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f762w = button3;
        button3.setOnClickListener(this.f739S);
        if (TextUtils.isEmpty(this.f763x) && this.f765z == null) {
            this.f762w.setVisibility(8);
        } else {
            this.f762w.setText(this.f763x);
            Drawable drawable3 = this.f765z;
            if (drawable3 != null) {
                int i13 = this.f743d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f762w.setCompoundDrawables(this.f765z, null, null, null);
            }
            this.f762w.setVisibility(0);
            i10 |= 4;
        }
        if (m749z(this.f740a)) {
            if (i10 == 1) {
                m750b(this.f754o);
            } else if (i10 == 2) {
                m750b(this.f758s);
            } else if (i10 == 4) {
                m750b(this.f762w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: v */
    public final void m770v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f742c.findViewById(C6371f.f24353B);
        this.f721A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f721A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f726F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f745f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f721A.removeView(this.f726F);
        if (this.f746g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f721A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f721A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f746g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: w */
    public final void m771w(ViewGroup viewGroup) {
        View viewInflate = this.f747h;
        if (viewInflate == null) {
            viewInflate = this.f748i != 0 ? LayoutInflater.from(this.f740a).inflate(this.f748i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !m748a(viewInflate)) {
            this.f742c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f742c.findViewById(C6371f.f24387o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f753n) {
            frameLayout.setPadding(this.f749j, this.f750k, this.f751l, this.f752m);
        }
        if (this.f746g != null) {
            ((LinearLayout.LayoutParams) ((C0288b.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m772x(ViewGroup viewGroup) {
        if (this.f727G != null) {
            viewGroup.addView(this.f727G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f742c.findViewById(C6371f.f24371T).setVisibility(8);
            return;
        }
        this.f724D = (ImageView) this.f742c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f744e) || !this.f736P) {
            this.f742c.findViewById(C6371f.f24371T).setVisibility(8);
            this.f724D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f742c.findViewById(C6371f.f24383k);
        this.f725E = textView;
        textView.setText(this.f744e);
        int i10 = this.f722B;
        if (i10 != 0) {
            this.f724D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f723C;
        if (drawable != null) {
            this.f724D.setImageDrawable(drawable);
        } else {
            this.f725E.setPadding(this.f724D.getPaddingLeft(), this.f724D.getPaddingTop(), this.f724D.getPaddingRight(), this.f724D.getPaddingBottom());
            this.f724D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    public final void m773y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f742c.findViewById(C6371f.f24397y);
        View viewFindViewById4 = viewFindViewById3.findViewById(C6371f.f24372U);
        View viewFindViewById5 = viewFindViewById3.findViewById(C6371f.f24386n);
        View viewFindViewById6 = viewFindViewById3.findViewById(C6371f.f24384l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(C6371f.f24388p);
        m771w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(C6371f.f24372U);
        View viewFindViewById8 = viewGroup.findViewById(C6371f.f24386n);
        View viewFindViewById9 = viewGroup.findViewById(C6371f.f24384l);
        ViewGroup viewGroupM757i = m757i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM757i2 = m757i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM757i3 = m757i(viewFindViewById9, viewFindViewById6);
        m770v(viewGroupM757i2);
        m769u(viewGroupM757i3);
        m772x(viewGroupM757i);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupM757i == null || viewGroupM757i.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupM757i3 == null || viewGroupM757i3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupM757i2 != null && (viewFindViewById2 = viewGroupM757i2.findViewById(C6371f.f24367P)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f721A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f745f == null && this.f746g == null) ? null : viewGroupM757i.findViewById(C6371f.f24370S);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM757i2 != null && (viewFindViewById = viewGroupM757i2.findViewById(C6371f.f24368Q)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f746g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m774a(z11, z12);
        }
        if (!z10) {
            View view = this.f746g;
            if (view == null) {
                view = this.f721A;
            }
            if (view != null) {
                m764p(viewGroupM757i2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f746g;
        if (listView2 == null || (listAdapter = this.f728H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f729I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }
}
