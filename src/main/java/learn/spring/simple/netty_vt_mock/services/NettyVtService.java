package learn.spring.simple.netty_vt_mock.services;

import org.springframework.stereotype.Service;

@Service
public class NettyVtService {
    public String getResultPost(String s){
        return "Your message: \"" + s + "\"";
    }
}
