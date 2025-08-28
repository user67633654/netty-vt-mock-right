package learn.spring.simple.netty_vt_mock.controllers;

import learn.spring.simple.netty_vt_mock.services.NettyVtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/requests")
public class NettyVtController {
    private final Logger logger = LoggerFactory.getLogger(NettyVtController.class);
    private NettyVtService nettyVtService;
    private int delayForGetRequestMilliseconds = 1_000;
    private int delayForPostRequestMilliseconds = 2_000;
    @Autowired
    public void setSimpleService(NettyVtService nettyVtService){
        this.nettyVtService = nettyVtService;
    }
    @PostMapping("/post")
    public ResponseEntity getResponsePost(@RequestBody String requestBody) throws InterruptedException {
        logger.info("POST method");
        Thread.sleep(delayForPostRequestMilliseconds);
        return ResponseEntity.status(HttpStatus.OK).body("POST method, input body:\n"
                + requestBody + "\n" + nettyVtService.getResultPost(requestBody));
    }

    @GetMapping("/get")
    public ResponseEntity getResponseGet() throws InterruptedException {
        logger.info("GET method");
        Thread.sleep(delayForGetRequestMilliseconds);
        return ResponseEntity.ok("request info");
    }

    @PostMapping("/change/delay/post/{newDelay}")
    public ResponseEntity changeDelayPost(@PathVariable(name = "newDelay") String newDelay){
        delayForPostRequestMilliseconds = Integer.valueOf(newDelay);
        return ResponseEntity.ok("Время задержки для пост-метода было замено на "
                + delayForPostRequestMilliseconds);
    }

    @PostMapping("/change/delay/get")
    public ResponseEntity changeDelayGet(@RequestBody int newDelay){
        delayForGetRequestMilliseconds = newDelay;
        return ResponseEntity.ok("Время задержки для пост-метода было замено на "
                + delayForGetRequestMilliseconds);
    }
}
