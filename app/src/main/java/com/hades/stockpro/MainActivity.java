package com.hades.stockpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(36, 48, 36, 48);
        root.setBackgroundColor(Color.rgb(17, 24, 39));
        scroll.addView(root);

        TextView title = text("HADES STOCK PRO", 30, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView sub = text("AI 주식 분석 · 공시/뉴스/재무/주가 검증형", 16, false);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        addCard(root, "오늘의 상태", "APK 정상 실행 완료\nGitHub Actions 빌드 성공\nAndroid Studio 없이 생성된 앱");
        addCard(root, "핵심 원칙", "CANSLIM 기반 분석\n거래량 필터 적용\n손절/익절 기준 반영\n5종목 이하 포트폴리오 관리");
        addCard(root, "다음 업그레이드", "실시간 데이터 API 연결\nHADES Score 계산 엔진 연결\n관심종목 저장\n알림 기능 추가");

        Button btn = new Button(this);
        btn.setText("HADES STOCK PRO 시작");
        btn.setTextSize(18);
        btn.setAllCaps(false);
        btn.setOnClickListener(v -> Toast.makeText(this, "HADES STOCK PRO 실행 준비 완료", Toast.LENGTH_LONG).show());
        root.addView(btn, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(scroll);
    }

    private TextView text(String s, int size, boolean bold) {
        TextView tv = new TextView(this);
        tv.setText(s);
        tv.setTextSize(size);
        tv.setTextColor(Color.WHITE);
        tv.setPadding(0, 8, 0, 18);
        if (bold) tv.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        return tv;
    }

    private void addCard(LinearLayout root, String header, String body) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(28, 24, 28, 24);
        card.setBackgroundColor(Color.rgb(31, 41, 55));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cp.setMargins(0, 14, 0, 14);
        root.addView(card, cp);

        TextView h = text(header, 20, true);
        card.addView(h);
        TextView b = text(body, 15, false);
        card.addView(b);
    }
}
