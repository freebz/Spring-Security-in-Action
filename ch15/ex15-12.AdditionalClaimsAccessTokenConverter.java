// 예제 15.12 맞춤형 AccessTokenConverter 구현

public class AdditionalClaimsAccessTokenConverter
extends JwtAccessTokenConverter {

    @Override
    public OAuth2Authentication
            extractAuthentication(Map<String, ?> map) {
        
        var authentication =
            super.extractAuthentication(map);
        
        authentication.setDetails(map);

        return authentication;
    }
}