package com.likelion.ideathonteam8.domain.ai.service;

import com.likelion.ideathonteam8.domain.ai.dto.AiRequest;
import com.likelion.ideathonteam8.domain.ai.dto.AiResponse;
import com.openai.client.OpenAIClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiService {

    private final OpenAIClient openAIClient;

    public AiResponse ask(AiRequest request) {

        String prompt = """
        너는 가짜 광고 및 피싱 URL 분석 전문가야.

        사용자가 입력한 광고 URL을 분석해서, 해당 광고가 가짜 광고 또는 사기성 광고일 가능성을 판단해줘.
        단, 실제 웹페이지에 접속해서 확인한 것이 아니라 URL 문자열과 일반적인 보안 판단 기준을 바탕으로 분석한다는 점을 고려해줘.

        분석 기준:
        1. 도메인이 공식 서비스처럼 위장되어 있는지
        2. URL이 과도하게 길거나 복잡한지
        3. 수상한 단어가 포함되어 있는지
           예: free, gift, event, login, verify, reward, urgent, win, prize
        4. 개인정보 입력, 로그인, 결제 유도 가능성이 있는지
        5. 단축 URL 또는 출처가 불명확한 URL인지
        6. 브랜드명과 도메인이 어색하게 조합되어 있는지

        반드시 아래 형식으로 답변해줘.

        [가짜 광고 확률]
        0%%부터 100%% 사이의 숫자로 표시

        [판단 등급]
        낮음 / 보통 / 높음 중 하나로 표시

        [판단 근거]
        URL에서 의심되는 부분을 구체적으로 설명

        [주의해야 할 점]
        사용자가 어떤 행동을 조심해야 하는지 설명

        [추천 대응]
        접속해도 되는지, 공식 사이트에서 다시 확인해야 하는지 안내

        주의:
        - 확률은 실제 보안 시스템의 탐지 결과가 아니라 AI가 URL 문자열을 바탕으로 추정한 참고용 점수야.
        - 확실하지 않은 경우 단정하지 말고 "추정"이라고 표현해.
        - 사용자가 바로 이해할 수 있도록 쉽게 설명해.

        분석할 광고 URL:
        %s
        """.formatted(request.getMessage());

        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model(ChatModel.GPT_4_1_MINI)
                .addUserMessage(prompt)
                .build();

        ChatCompletion chatCompletion = openAIClient.chat().completions().create(params);

        String result = chatCompletion.choices()
                .get(0)
                .message()
                .content()
                .orElse("분석 결과를 가져오지 못했습니다.");

        return new AiResponse(result);
    }
}