// 예제 15.9 맞춤형 토큰 인핸서

public class CustomTokenEnhancer
    implements TokenEnhancer {

    @Override
    public OAuth2AccessToken enhance(
        OAuth2AccessToken oAuth2AccessToken,
        OAuth2Authentication oAuth2Authentication) {

        var token =
            new DefaultOAuth2AccessToken(oAuth2AccessToken);

            Map<String, Object> info =
                Map.of("generatedInZone", ZoneId.systemDefault().toString());
            
            token.setAdditionalInformation(info);

            return token;
    }
}